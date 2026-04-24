package com.hmall.service;

import com.hmall.domain.po.Address;

import java.util.List;

public interface IAddressService {
    Address getById(Long id);

    List<Address> queryByUserId(Long userId);
}
