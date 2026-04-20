package com.hmall.mapper;

import com.hmall.domain.po.PayOrder;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

public interface PayOrderMapper {
    PayOrder selectById(@Param("id") Long id);

    PayOrder selectByBizOrderNo(@Param("bizOrderNo") Long bizOrderNo);

    int insert(PayOrder payOrder);

    int updateById(PayOrder payOrder);

    int updateSuccess(@Param("id") Long id,
                      @Param("status") Integer status,
                      @Param("successTime") LocalDateTime successTime,
                      @Param("notCommit") Integer notCommit,
                      @Param("waitBuyerPay") Integer waitBuyerPay);
}