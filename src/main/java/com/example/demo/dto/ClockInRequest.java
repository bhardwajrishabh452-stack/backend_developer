package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClockInRequest {

    private Long workerId;
    private Long siteId;
}