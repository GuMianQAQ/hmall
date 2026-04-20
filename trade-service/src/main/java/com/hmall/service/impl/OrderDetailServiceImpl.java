package com.hmall.service.impl;

import com.hmall.domain.po.OrderDetail;
import com.hmall.mapper.OrderDetailMapper;
import com.hmall.service.IOrderDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailServiceImpl implements IOrderDetailService {

    private final OrderDetailMapper orderDetailMapper;

    @Override
    public boolean saveBatch(List<OrderDetail> details) {
        if (details == null || details.isEmpty()) {
            return true;
        }
        return orderDetailMapper.insertBatch(details) > 0;
    }
}