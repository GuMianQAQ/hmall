package com.hmall.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hmall.common.domain.PageDTO;
import com.hmall.common.domain.PageQuery;
import com.hmall.common.exception.BizIllegalException;
import com.hmall.common.utils.BeanUtils;
import com.hmall.domain.dto.ItemDTO;
import com.hmall.domain.dto.OrderDetailDTO;
import com.hmall.domain.po.Item;
import com.hmall.domain.query.ItemPageQuery;
import com.hmall.mapper.ItemMapper;
import com.hmall.service.IItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements IItemService {

    private final ItemMapper itemMapper;

    @Override
    public PageDTO<ItemDTO> queryItemByPage(PageQuery query) {
        PageHelper.startPage(query.getPageNo(), query.getPageSize(), query.toOrderBy("update_time", false));
        List<Item> items = itemMapper.selectPage(query.toOrderBy("update_time", false));
        return PageDTO.of(new PageInfo<>(items), ItemDTO.class);
    }

    @Override
    public PageDTO<ItemDTO> search(ItemPageQuery query) {
        PageHelper.startPage(query.getPageNo(), query.getPageSize(), query.toOrderBy("update_time", false));
        List<Item> items = itemMapper.searchPage(
                query.getKey(),
                query.getBrand(),
                query.getCategory(),
                query.getMinPrice(),
                query.getMaxPrice(),
                query.toOrderBy("update_time", false)
        );
        return PageDTO.of(new PageInfo<>(items), ItemDTO.class);
    }

    @Override
    public Item getById(Long id) {
        return itemMapper.selectById(id);
    }

    @Override
    public boolean save(Item item) {
        return itemMapper.insert(item) > 0;
    }

    @Override
    public boolean updateById(Item item) {
        return itemMapper.updateById(item) > 0;
    }

    @Override
    public boolean removeById(Long id) {
        return itemMapper.deleteById(id) > 0;
    }

    @Override
    public void deductStock(List<OrderDetailDTO> items) {
        try {
            for (OrderDetailDTO item : items) {
                itemMapper.updateStock(item);
            }
        } catch (Exception e) {
            throw new BizIllegalException("更新库存异常，可能是库存不足!", e);
        }
    }

    @Override
    public List<ItemDTO> queryItemByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyList(itemMapper.selectByIds(ids), ItemDTO.class);
    }
}