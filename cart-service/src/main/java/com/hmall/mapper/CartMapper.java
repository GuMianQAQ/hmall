package com.hmall.mapper;

import com.hmall.domain.po.Cart;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

public interface CartMapper {
    int insert(Cart cart);

    int updateById(Cart cart);

    int deleteById(@Param("id") Long id);

    List<Cart> selectByUserId(@Param("userId") Long userId);

    int countByUserId(@Param("userId") Long userId);

    int countByUserIdAndItemId(@Param("userId") Long userId, @Param("itemId") Long itemId);

    int deleteByUserIdAndItemIds(@Param("userId") Long userId, @Param("itemIds") Collection<Long> itemIds);

    void updateNum(@Param("itemId") Long itemId, @Param("userId") Long userId);
}