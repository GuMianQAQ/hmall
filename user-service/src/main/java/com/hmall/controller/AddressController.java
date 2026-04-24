package com.hmall.controller;

import com.hmall.common.exception.BadRequestException;
import com.hmall.common.utils.BeanUtils;
import com.hmall.common.utils.CollUtils;
import com.hmall.common.utils.UserContext;
import com.hmall.domain.dto.AddressDTO;
import com.hmall.domain.po.Address;
import com.hmall.service.IAddressService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "address api")
@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final IAddressService addressService;

    @ApiOperation("query address by id")
    @GetMapping("{addressId}")
    public AddressDTO findAddressById(@ApiParam("address id") @PathVariable("addressId") Long id) {
        Address address = addressService.getById(id);
        Long userId = UserContext.getUser();
        if (!address.getUserId().equals(userId)) {
            throw new BadRequestException("address does not belong to current user");
        }
        return BeanUtils.copyBean(address, AddressDTO.class);
    }

    @ApiOperation("query current user addresses")
    @GetMapping
    public List<AddressDTO> findMyAddresses() {
        List<Address> list = addressService.queryByUserId(UserContext.getUser());
        if (CollUtils.isEmpty(list)) {
            return CollUtils.emptyList();
        }
        return BeanUtils.copyList(list, AddressDTO.class);
    }
}
