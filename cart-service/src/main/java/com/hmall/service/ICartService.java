package com.hmall.service;

import com.hmall.domain.dto.CartFormDTO;
import com.hmall.domain.po.Cart;
import com.hmall.domain.vo.CartVO;

import java.util.Collection;
import java.util.List;

public interface ICartService {
    void addItem2Cart(CartFormDTO cartFormDTO);

    boolean updateById(Cart cart);

    boolean removeById(Long id);

    List<CartVO> queryMyCarts();

    void removeByItemIds(Collection<Long> itemIds);

    void removeByUserIdAndItemIds(Long userId, Collection<Long> itemIds);
}
