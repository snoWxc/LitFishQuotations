package group.litfish.litfishgroupquotations.service;


public interface GoodsService {
    void SecKill();

    Integer getGoodsStock(Long id);

    void decreaseGoodsStock(Long id);
}
