package com.hmall.service.impl;

import com.hmall.common.exception.BizIllegalException;
import com.hmall.common.utils.BeanUtils;
import com.hmall.domain.dto.ItemDTO;
import com.hmall.domain.dto.OrderDetailDTO;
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