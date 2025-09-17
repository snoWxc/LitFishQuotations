package group.litfish.litfishgroupquotations.Consumer;

import group.litfish.litfishgroupquotations.service.GoodsService;
import org.redisson.api.RAtomicLong;
import org.redisson.api.RLock;
import org.redisson.api.RSet;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component

public class SeckillMessageConsumer {
    private static final Logger log = LoggerFactory.getLogger(SeckillMessageConsumer.class);

    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private GoodsService goodsService;

    @RabbitListener(queues = "seckill.order.queue")
    public void handleSeckillMessage(Map<String,Object> message){
        Long goodsId = Long.valueOf(message.get("goodsId").toString());
        Long userId = Long.valueOf(message.get("userId").toString());

        RLock userLock = redissonClient.getLock("seckill:userlock:" + userId);
        try{
            if(userLock.tryLock(10,-1, TimeUnit.MILLISECONDS)){
                try {
                    RSet<Object> boughtUsers = redissonClient.getSet("seckill:users:" + goodsId);
//                    if (boughtUsers.contains(userId)) {
//                        log.warn("用户[{}]重复抢购商品[{}]", userId, goodsId);
//                        return; // 直接丢弃消息，确认消费
//                    }

                    RAtomicLong currentStock = redissonClient.getAtomicLong("seckill:stock:" + goodsId);
                    long currentStockAfterDecrement = currentStock.decrementAndGet();
                    if(currentStockAfterDecrement < 0){
                        // 库存不足，回滚+1
                        currentStock.incrementAndGet();
//                        log.info("商品[{}]库存不足，用户[{}]抢购失败", goodsId, userId);
                        return;
                    }

                    boughtUsers.add(userId);
                    goodsService.decreaseGoodsStock(goodsId);
//                    log.info("用户成功抢购商品");
                }finally {
                    if(userLock.isLocked() && userLock.isHeldByCurrentThread()){
                        try {
                            userLock.unlock();
                        } catch (IllegalMonitorStateException e) {
                            // 忽略已经自动释放的锁
                            log.debug("锁已被自动释放: {}", e.getMessage());
                        }
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
