package com.zcm.hp.service;

import com.zcm.hp.bean.Stock;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
public interface StockService extends IService<Stock> {

    void updateByIds(Stock stock);
}
