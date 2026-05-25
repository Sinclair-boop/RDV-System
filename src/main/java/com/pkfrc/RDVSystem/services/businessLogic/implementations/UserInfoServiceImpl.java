package com.pkfrc.RDVSystem.services.businessLogic.implementations;

import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RegisterResponse;
import com.pkfrc.RDVSystem.definitions.mapper.IUserInfoMapper;
import com.pkfrc.RDVSystem.definitions.mapper.UserInfoMapper;
import com.pkfrc.RDVSystem.models.UserInfo;
import com.pkfrc.RDVSystem.models.repository.UserInfoRepository;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserInfoServiceImpl implements UserDetailsService, UserInfoService {

    private final UserInfoRepository repository;
    private final PasswordEncoder encoder;
    private final UserInfoMapper userInfoMapper;
    private final IUserInfoMapper iuserInfoMapper;

    @Autowired
    public UserInfoServiceImpl(UserInfoRepository repository, PasswordEncoder encoder, UserInfoMapper userInfoMapper, IUserInfoMapper iuserInfoMapper) {
        this.repository = repository;
        this.encoder = encoder;
        this.userInfoMapper = userInfoMapper;
        this.iuserInfoMapper = iuserInfoMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> userInfo = repository.findByEmail(username);

        if (userInfo.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        UserInfo user = userInfo.get();
        List<GrantedAuthority> authorities = Arrays.stream(user.getRoles().split(","))
                .map(role -> new SimpleGrantedAuthority(role.trim()))
                .collect(Collectors.toList());

        return new User(user.getEmail(), user.getPassword(), authorities);
    }

    @Override
    public String addUser(RegisterRequest userInfo) {
        var entity = userInfoMapper.toEntity(userInfo);
        entity.setPassword(encoder.encode(userInfo.password()));
        repository.save(entity);
        return "User added successfully!";
    }
    @Override
    public RegisterResponse getUserByEmail(String email) {
        UserInfo user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return iuserInfoMapper.toDto(user);
    }
}
