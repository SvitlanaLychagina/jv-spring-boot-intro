package com.example.bookstore.validation;

import com.example.bookstore.dto.user.UserRegistrationRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Objects;

public class FieldMatchValidator implements
        ConstraintValidator<FieldMatch, UserRegistrationRequestDto> {
    @Override
    public boolean isValid(UserRegistrationRequestDto requestDto,
                           ConstraintValidatorContext constraintValidatorContext) {
        if (requestDto.getPassword() == null || requestDto.getRepeatPassword() == null) {
            return false;
        }
        return Objects.equals(requestDto.getPassword(), requestDto.getRepeatPassword());
    }
}
