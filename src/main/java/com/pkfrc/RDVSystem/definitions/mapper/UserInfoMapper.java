package com.pkfrc.RDVSystem.definitions.mapper;

import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.models.UserInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserInfoMapper {
    private final IUserInfoMapper  userInfoMapper;

    public UserInfo toEntity(RegisterRequest dto){
        var entity = userInfoMapper.toEntity(dto);
        entity.setRoles(dto.getRoles().name());
        return entity;
    }
}
