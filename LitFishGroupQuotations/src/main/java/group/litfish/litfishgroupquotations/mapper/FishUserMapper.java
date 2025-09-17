package group.litfish.litfishgroupquotations.mapper;

import group.litfish.litfishgroupquotations.entity.FishUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FishUserMapper {

    FishUser getFishUserById(@Param("id") Long id);

    FishUser getFishUserByName(@Param("name") String name);
}
