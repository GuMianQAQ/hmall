package com.hmall.mapper;

import com.hmall.domain.po.OrderDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderDetailMapper {
    int insertBatch(@Param("list") List<OrderDetail> list);
}