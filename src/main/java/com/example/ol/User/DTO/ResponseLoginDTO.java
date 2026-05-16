package com.example.ol.User.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseLoginDTO {
    private String token;
    private int expiredIn;
}
