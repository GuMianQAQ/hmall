package com.hmall.controller;

import com.hmall.domain.dto.CartFormDTO;
import com.hmall.domain.po.Cart;
import com.hmall.domain.vo.CartVO;
import com.hmall.service.ICartService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "cart api")
@RestController
@RequestMapping("/carts")
@RequiredArgsConstructor
public class CartController {
    private final ICartService cartService;

    @ApiOperation("add item to cart")
    @PostMapping
    public void addItem2Cart(@Valid @RequestBody CartFormDTO cartFormDTO) {
        cartService.addItem2Cart(cartFormDTO);
    }

    @ApiOperation("update cart")
    @PutMapping
    public void updateCart(@RequestBody Cart cart) {
        cartService.updateById(cart);
    }

    @ApiOperation("delete cart item")
    @DeleteMapping("{id}")
    public void deleteCartItem(@Param("cart item id") @PathVariable("id") Long id) {
        cartService.removeById(id);
    }

    @ApiOperation("query cart list")
    @ApiImplicitParam(name = "authorization", value = "token", required = true, paramType = "header")
    @GetMapping
    public List<CartVO> queryMyCarts() {
        return cartService.queryMyCarts();
    }

    @ApiOperation("batch delete cart items")
    @ApiImplicitParam(name = "ids", value = "cart item ids")
    @DeleteMapping
    public void deleteCartItemByIds(@RequestParam("ids") List<Long> ids) {
        cartService.removeByItemIds(ids);
    }

    @ApiOperation("internal api: batch delete by user id")
    @DeleteMapping("/internal")
    public void deleteCartItemByIdsAndUser(@RequestParam("ids") List<Long> ids,
                                           @RequestParam("userId") Long userId) {
        cartService.removeByUserIdAndItemIds(userId, ids);
    }
}
