package com.example.task02.mapper;

import com.example.task02.entity.UserEntity;
import com.example.task02.generated.CreateUserRequest;
import com.example.task02.generated.UpdateUserRequest;
import com.example.task02.generated.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toUserEntity(CreateUserRequest userRequest);
    User toUser(UserEntity entity);
    List<User> toUsers(List<UserEntity> userEntities);

    void updateUserEntityFromUserRequest(
            UpdateUserRequest userRequest,
            @MappingTarget UserEntity userEntity
    );

}
