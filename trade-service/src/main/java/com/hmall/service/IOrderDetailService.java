package com.hmall.service;

import com.hmall.domain.po.OrderDetail;

import java.util.List;

public interface IOrderDetailService {
    boolean saveBatch(List<OrderDetail> details);
}