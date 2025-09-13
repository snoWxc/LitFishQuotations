package group.litfish.litfishgroupquotations.service.impl;

import group.litfish.litfishgroupquotations.entity.Quotation;
import group.litfish.litfishgroupquotations.mapper.QuotationMapper;
import group.litfish.litfishgroupquotations.service.QuotationService;
import org.apache.dubbo.config.annotation.DubboService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@DubboService
public class QuotationServiceImpl implements QuotationService {
    private final QuotationMapper quotationMapper;
    private final RedissonClient redissonClient;
    @Autowired
    public QuotationServiceImpl(QuotationMapper quotationMapper, RedissonClient redissonClient) {
        this.quotationMapper = quotationMapper;
        this.redissonClient = redissonClient;
    }

    @Override
    public List<Quotation> getQuotationList(Quotation quotation) {
        RLock lock = redissonClient.getLock("newLock");
        try{
            boolean isLock = lock.tryLock(5,30, TimeUnit.SECONDS);
            if(isLock){
                try{
                    List<Quotation> quotationList = quotationMapper.getQuotationList(quotation);
                    return quotationList;
                }finally {
                    lock.unlock();
                }
            }else{
                System.out.println("获取锁失败");
            }

        }catch (InterruptedException e){
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}
