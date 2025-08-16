package com.yuvraj.dream_shops.service.user;

import com.yuvraj.dream_shops.dto.UserDto;
import com.yuvraj.dream_shops.model.User;
import com.yuvraj.dream_shops.request.CreateUserRequest;
import com.yuvraj.dream_shops.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);
    UserDto convertUserToDto(User user);
    User getAuthenticatedUser();
}
