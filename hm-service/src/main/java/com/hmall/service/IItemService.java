package com.hmall.service;

import com.hmall.common.domain.PageDTO;
import com.hmall.common.domain.PageQuery;
import com.hmall.domain.dto.ItemDTO;
import com.hmall.domain.dto.OrderDetailDTO;
import com.hmall.domain.po.Item;
import com.hmall.domain.query.ItemPageQuery;

import java.util.Collection;
import java.util.List;

public interface IItemService {
    PageDTO<ItemDTO> queryItemByPage(PageQuery query);

    PageDTO<ItemDTO> search(ItemPageQuery query);

    Item getById(Long id);

    boolean save(Item item);

    boolean updateById(Item item);

    boolean removeById(Long id);

    void deductStock(List<OrderDetailDTO> items);

    List<ItemDTO> queryItemByIds(Collection<Long> ids);
}