package net.dwellup.realtor.dto;

import lombok.Data;

@Data
public class SignupRequestDTO {
    private Long nid;
    private String name;
    private String password;
    private String userType;
}
