package com.hmall.service.impl;

import cn.hutool.core.util.StrUtil;
import com.hmall.api.client.ItemClient;
import com.hmall.api.dto.ItemDTO;
import com.hmall.common.exception.BizIllegalException;
import com.hmall.common.utils.BeanUtils;
import com.hmall.common.utils.CollUtils;
import com.hmall.common.utils.UserContext;
import com.hmall.config.CartProperties;
import com.hmall.domain.dto.CartFormDTO;
import com.hmall.domain.po.Cart;
import com.hmall.domain.vo.CartVO;
import com.hmall.mapper.CartMapper;
import com.hmall.service.ICartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements ICartService {

    private final CartMapper cartMapper;
    private final ItemClient itemClient;
    private final CartProperties cartProperties;

    @Override
    public void addItem2Cart(CartFormDTO cartFormDTO) {
        Long userId = UserContext.getUser();
        if (checkItemExists(cartFormDTO.getItemId(), userId)) {
            cartMapper.updateNum(cartFormDTO.getItemId(), userId);
            return;
        }
        checkCartsFull(userId);
        Cart cart = BeanUtils.copyBean(cartFormDTO, Cart.class);
        cart.setUserId(userId);
        cartMapper.insert(cart);
    }

    @Override
    public boolean updateById(Cart cart) {
        return cartMapper.updateById(cart) > 0;
    }

    @Override
    public boolean removeById(Long id) {
        return cartMapper.deleteById(id) > 0;
    }

    @Override
    public List<CartVO> queryMyCarts() {
        List<Cart> carts = cartMapper.selectByUserId(UserContext.getUser());
        if (CollUtils.isEmpty(carts)) {
            return CollUtils.emptyList();
        }
        List<CartVO> vos = BeanUtils.copyList(carts, CartVO.class);
        handleCartItems(vos);
        return vos;
    }

    private void handleCartItems(List<CartVO> vos) {
        Set<Long> itemIds = vos.stream().map(CartVO::getItemId).collect(Collectors.toSet());
        List<ItemDTO> items = queryItemsByRemote(itemIds);
        if (CollUtils.isEmpty(items)) {
            return;
        }
        Map<Long, ItemDTO> itemMap = items.stream().collect(Collectors.toMap(ItemDTO::getId, Function.identity()));
        for (CartVO v : vos) {
            ItemDTO item = itemMap.get(v.getItemId());
            if (item == null) {
                continue;
            }
            v.setNewPrice(item.getPrice());
            v.setStatus(item.getStatus());
            v.setStock(item.getStock());
        }
    }

    private List<ItemDTO> queryItemsByRemote(Collection<Long> itemIds) {
        if (CollUtils.isEmpty(itemIds)) {
            return CollUtils.emptyList();
        }
        List<ItemDTO> items = itemClient.queryItemByIds(itemIds);
        return items == null ? CollUtils.emptyList() : items;
    }

    @Override
    public void removeByItemIds(Collection<Long> itemIds) {
        cartMapper.deleteByUserIdAndItemIds(UserContext.getUser(), itemIds);
    }

    @Override
    public void removeByUserIdAndItemIds(Long userId, Collection<Long> itemIds) {
        cartMapper.deleteByUserIdAndItemIds(userId, itemIds);
    }

    private void checkCartsFull(Long userId) {
        int count = cartMapper.countByUserId(userId);
        int maxAmount = cartProperties.getMaxAmount() == null || cartProperties.getMaxAmount() <= 0
                ? 10 : cartProperties.getMaxAmount();
        if (count >= maxAmount) {
            throw new BizIllegalException(StrUtil.format("璐墿杞﹀凡婊★紝鏈€澶ф暟閲忎负 {}", maxAmount));
        }
    }

    private boolean checkItemExists(Long itemId, Long userId) {
        return cartMapper.countByUserIdAndItemId(userId, itemId) > 0;
    }
}
