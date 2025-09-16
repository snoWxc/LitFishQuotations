package group.litfish.litfishgroupquotations.service.impl;

import group.litfish.litfishgroupquotations.mapper.GoodsMapper;
import group.litfish.litfishgroupquotations.service.GoodsService;
import org.springframework.stereotype.Service;

@Service
public class GoodsServiceImpl implements GoodsService {

    private final GoodsMapper goodsMapper;

    public GoodsServiceImpl(GoodsMapper goodsMapper) {
        this.goodsMapper = goodsMapper;
    }

    @Override
    public void SecKill() {

    }

    @Override
    public Integer getGoodsStock(Long id) {
        Integer goodsStock = goodsMapper.getGoodsStock(id);
        return goodsStock;
    }

    @Override
    public void decreaseGoodsStock(Long id) {
        goodsMapper.decreaseGoodsStock(id);
    }


}
