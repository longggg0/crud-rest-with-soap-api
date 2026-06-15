package com.example.task02.service;

import com.example.task02.generated.*;

public interface UserService {

    CreateUserResponse createUser(CreateUserRequest userRequest);

    UpdateUserResponse updateUser(UpdateUserRequest userRequest);

    GetAllUsersResponse getAllUser(GetAllUsersRequest usersRequest);

    GetUserResponse getUser(GetUserRequest userRequest);

    DeleteUserResponse delete(DeleteUserRequest userRequest);

}
