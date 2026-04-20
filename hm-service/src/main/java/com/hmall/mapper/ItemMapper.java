package com.hmall.mapper;

import com.hmall.domain.dto.OrderDetailDTO;
import com.hmall.domain.po.Item;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

public interface ItemMapper {
    Item selectById(@Param("id") Long id);

    List<Item> selectByIds(@Param("ids") Collection<Long> ids);

    List<Item> selectPage(@Param("orderBy") String orderBy);

    List<Item> searchPage(@Param("key") String key,
                          @Param("brand") String brand,
                          @Param("category") String category,
                          @Param("minPrice") Integer minPrice,
                          @Param("maxPrice") Integer maxPrice,
                          @Param("orderBy") String orderBy);

    int insert(Item item);

    int updateById(Item item);

    int deleteById(@Param("id") Long id);

    void updateStock(OrderDetailDTO orderDetail);
}