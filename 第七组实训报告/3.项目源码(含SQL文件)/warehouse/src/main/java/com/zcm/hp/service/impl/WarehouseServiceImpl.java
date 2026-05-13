package com.zcm.hp.service.impl;

import com.zcm.hp.bean.Warehouse;
import com.zcm.hp.mapper.WarehouseMapper;
import com.zcm.hp.service.WarehouseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
@Service

public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {

    @Resource
    WarehouseMapper warehouseMapper;

    @Override
    public Integer getMaximumId() {
        return warehouseMapper.getMaximumId();
    }
}
