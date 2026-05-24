package com.pkfrc.RDVSystem.services.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RegisterResponse;

public interface UserInfoService {
    String addUser(RegisterRequest userInfo);

    RegisterResponse getUserByEmail(String email);
}
