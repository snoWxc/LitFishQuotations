package group.litfish.litfishgroupquotations.service;

import group.litfish.litfishgroupquotations.entity.FishUser;

import java.util.List;

public interface FishUserService {
    List<FishUser> getAllFishUser();

    FishUser getFishUserById(Long id);

    FishUser getFishUserByName(String name);
}
