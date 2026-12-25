package com.spendkaro.otp.mapper;

import com.spendkaro.otp.dto.CreateOtpRequest;
import com.spendkaro.otp.entity.Otp;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OtpMapper {

    Otp toEntity(CreateOtpRequest request);

}
