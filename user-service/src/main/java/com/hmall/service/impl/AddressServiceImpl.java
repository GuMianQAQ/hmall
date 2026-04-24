package com.hmall.service.impl;

import com.hmall.domain.po.Address;
import com.hmall.mapper.AddressMapper;
import com.hmall.service.IAddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements IAddressService {

    private final AddressMapper addressMapper;

    @Override
    public Address getById(Long id) {
        return addressMapper.selectById(id);
    }

    @Override
    public List<Address> queryByUserId(Long userId) {
        return addressMapper.selectByUserId(userId);
    }
}
