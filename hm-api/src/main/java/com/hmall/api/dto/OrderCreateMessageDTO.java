package com.hmall.api.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderCreateMessageDTO {
    private Long userId;
    private List<OrderDetailDTO> details;
}
