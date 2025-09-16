package group.litfish.litfishgroupquotations.controller;

import group.litfish.litfishgroupquotations.Consumer.SeckillMessageConsumer;
import group.litfish.litfishgroupquotations.configuration.RabbitMQConfig;
import group.litfish.litfishgroupquotations.service.GoodsService;
import org.redisson.api.RAtomicLong;
import org.redisson.api.RSet;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/sec")
public class TestHighController {
    @Autowired
    public GoodsService goodsService;
    @Autowired
    public RedissonClient redissonClient;
    @Autowired
    public RabbitTemplate rabbitTemplate;
    private static final Logger log = LoggerFactory.getLogger(TestHighController.class);
    @PostConstruct
    public void initSecKillStock(){
        Integer stock = goodsService.getGoodsStock(1L);
        RAtomicLong stockCounter = redissonClient.getAtomicLong("seckill:stock:" + 1);
        stockCounter.set(stock);
    }

    @PostMapping("/{goodsId}")
    public ResponseEntity<Map<String,Object>> secKill(@PathVariable("goodsId")Long goodsId, @RequestHeader("userId") Long userId){
        Map<String,Object> res = new HashMap<>();

        RSet<Long> boughtUsers = redissonClient.getSet("seckill:users:" + goodsId);
//        if(boughtUsers.contains(userId)){
//            res.put("success",false);
//            res.put("message","您已参与本次活动");
//            log.info("您已参与本次活动");
//            return ResponseEntity.ok(res);
//        }

        RAtomicLong stockCounter = redissonClient.getAtomicLong("seckill:stock:" + goodsId);
        if(stockCounter.get() <= 0){
            res.put("success",false);
            res.put("message","商品已售罄");
//            log.info("商品已售罄");
            return ResponseEntity.ok(res);
        }

        // 3. 构造消息内容
        Map<String, Object> messageMap = new HashMap<>();
        messageMap.put("goodsId", goodsId);
        messageMap.put("userId", userId);

        try {
            rabbitTemplate.convertAndSend( RabbitMQConfig.EXCHANGE_SECKILL,
                    RabbitMQConfig.ROUTING_KEY_ORDER,
                    messageMap);
            res.put("success", true);
            res.put("message", "抢购请求已提交，正在处理中...");
//            log.info("抢购请求已提交，正在处理中...");
            return ResponseEntity.ok(res);
        }catch (Exception e){
            res.put("success", false);
            res.put("message", "系统繁忙，请重试");
//            log.info("系统繁忙，请重试.");
            return ResponseEntity.status(500).body(res);
        }


    }


}
