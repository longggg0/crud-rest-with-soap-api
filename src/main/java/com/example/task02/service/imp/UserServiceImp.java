package com.example.task02.service.imp;

import com.example.task02.entity.UserEntity;
import com.example.task02.generated.*;
import com.example.task02.mapper.UserMapper;
import com.example.task02.repository.UserRepo;
import com.example.task02.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {

    private final UserMapper userMapper;
    private final UserRepo userRepo;

    @Override
    public CreateUserResponse createUser(CreateUserRequest userRequest) {
        UserEntity userEntity = userMapper.toUserEntity(userRequest);
        UserEntity savedUser = userRepo.save(userEntity);
        CreateUserResponse userResponse = new CreateUserResponse();
        userResponse.setUser(userMapper.toUser(savedUser));
        return userResponse;
    }

    @Override
    public UpdateUserResponse updateUser(UpdateUserRequest userRequest) {
        UserEntity userEntity = userRepo.findById(userRequest.getId())
                .orElseThrow(()-> new RuntimeException(
                        "User not found ID : " + userRequest.getId()
                ));
        userMapper.updateUserEntityFromUserRequest(userRequest,userEntity);
        UserEntity saved = userRepo.save(userEntity);
        UpdateUserResponse response = new UpdateUserResponse();
        response.setUser(userMapper.toUser(saved));
        return response;
    }

    @Override
    public GetAllUsersResponse getAllUser(GetAllUsersRequest usersRequest) {
        List<UserEntity> userEntities = userRepo.findAll();
        GetAllUsersResponse response = new GetAllUsersResponse();
        response.getUsers().addAll(userMapper.toUsers(userEntities));
        return response;
    }

    @Override
    public GetUserResponse getUser(GetUserRequest userRequest) {
        UserEntity userEntity = userRepo.findById(userRequest.getId())
                .orElseThrow(()-> new RuntimeException(
                        "User not found ID : " + userRequest.getId()
                ));
        GetUserResponse response = new GetUserResponse();
        response.setUser(userMapper.toUser(userEntity));
        return response;
    }

    @Override
    public DeleteUserResponse delete(DeleteUserRequest userRequest) {
        UserEntity userEntity = userRepo.findById(userRequest.getId())
                .orElseThrow(()-> new RuntimeException(
                        "User not found ID : " + userRequest.getId()
                ));
        userRepo.delete(userEntity);
        DeleteUserResponse response = new DeleteUserResponse();
        response.setMessage("User ID " + userRequest.getId() + " deleted successfully");
        return response;
    }
}
