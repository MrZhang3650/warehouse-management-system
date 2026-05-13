package com.zcm.hp.service;

import com.zcm.hp.bean.Warehouse;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
public interface WarehouseService extends IService<Warehouse> {

    Integer getMaximumId();
}
