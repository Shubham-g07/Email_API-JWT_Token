package com.jwt.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class jwtRequest {
    @JsonProperty("username")
    private String userName;
    private String password;
}