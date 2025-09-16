package group.litfish.litfishgroupquotations.mapper;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodsMapper {
    Integer getGoodsStock(@Param("id") Long id);

    void decreaseGoodsStock(@Param("id") Long id);
}
