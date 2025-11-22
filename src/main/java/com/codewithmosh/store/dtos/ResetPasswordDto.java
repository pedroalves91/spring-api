package com.codewithmosh.store.dtos;

import lombok.Data;

@Data
public class ResetPasswordDto {
    private String oldPassword;
    private String newPassword;
}
