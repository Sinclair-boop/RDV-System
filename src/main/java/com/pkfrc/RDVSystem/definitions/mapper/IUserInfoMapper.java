package com.pkfrc.RDVSystem.definitions.mapper;

import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RegisterResponse;
import com.pkfrc.RDVSystem.models.UserInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IUserInfoMapper {
    RegisterResponse toDto(UserInfo userInfo);
    @Mapping(target = "roles", ignore = true)
    UserInfo toEntity(RegisterRequest dto);
}
