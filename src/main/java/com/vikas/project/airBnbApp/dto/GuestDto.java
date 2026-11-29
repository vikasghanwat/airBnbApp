package com.vikas.project.airBnbApp.dto;

import com.vikas.project.airBnbApp.entity.User;
import com.vikas.project.airBnbApp.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
}
