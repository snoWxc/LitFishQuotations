package group.litfish.litfishgroupquotations.service.impl;

import group.litfish.litfishgroupquotations.entity.FishUser;
import group.litfish.litfishgroupquotations.mapper.FishUserMapper;
import group.litfish.litfishgroupquotations.service.FishUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FishUserServiceImpl implements FishUserService {

    private final FishUserMapper fishUserMapper;

    public FishUserServiceImpl(FishUserMapper fishUserMapper) {
        this.fishUserMapper = fishUserMapper;
    }

    @Override
    public List<FishUser> getAllFishUser() {
        return null;
    }

    @Override
    public FishUser getFishUserById(Long id) {
        FishUser fishUserById = fishUserMapper.getFishUserById(id);
        return fishUserById;
    }

    @Override
    public FishUser getFishUserByName(String name) {
        FishUser fishUserByName = fishUserMapper.getFishUserByName(name);
        return fishUserByName;
    }
}
