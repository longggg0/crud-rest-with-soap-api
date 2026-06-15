package com.example.task02.endpoint;

import com.example.task02.generated.*;
import com.example.task02.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;

@Endpoint
@RequiredArgsConstructor
public class UserEndpoint {

    private static final String NAMESPACE = "http://example.com/users";
    private final UserService userService;
    private final DefaultWsdl11Definition users;

    @PayloadRoot(namespace = NAMESPACE , localPart = "CreateUserRequest")
    @ResponsePayload
    public CreateUserResponse createUser(@RequestPayload CreateUserRequest userRequest){
        CreateUserResponse userResponse = userService.createUser(userRequest);
        return  userResponse;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "GetUserRequest")
    @ResponsePayload
    public GetUserResponse getUse(@RequestPayload  GetUserRequest userRequest){
        GetUserResponse userResponse = userService.getUser(userRequest);
        return userResponse;
    }

    @PayloadRoot(namespace = NAMESPACE , localPart = "GetAllUsersRequest")
    @ResponsePayload
    public GetAllUsersResponse getAllUsers(@RequestPayload GetAllUsersRequest usersRequest){
        GetAllUsersResponse userResponse = userService.getAllUser(usersRequest);
        return userResponse;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "UpdateUserRequest")
    @ResponsePayload
    public UpdateUserResponse updateUser(@RequestPayload UpdateUserRequest userRequest){
        UpdateUserResponse userResponse = userService.updateUser(userRequest);
        return userResponse;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "DeleteUserRequest")
    @ResponsePayload
    public DeleteUserResponse deleteUser(@RequestPayload DeleteUserRequest deleteUserRequest){
        DeleteUserResponse userResponse = userService.delete(deleteUserRequest);
        return userResponse;
    }


}
