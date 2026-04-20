package com.hmall.mapper;

import com.hmall.domain.dto.OrderDetailDTO;
import com.hmall.domain.po.Item;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

public interface ItemMapper {
    List<Item> selectByIds(@Param("ids") Collection<Long> ids);

    void updateStock(OrderDetailDTO orderDetail);
}