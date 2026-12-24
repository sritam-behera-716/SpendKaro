package com.spendkaro.user.mapper;

import com.spendkaro.user.dto.RegisterRequest;
import com.spendkaro.user.dto.UserResponse;
import com.spendkaro.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    User toEntity(RegisterRequest request);

    UserResponse toResponse(User user);

}
