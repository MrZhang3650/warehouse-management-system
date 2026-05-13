package com.zcm.hp.service.impl;

import com.zcm.hp.bean.Stock;
import com.zcm.hp.mapper.StockMapper;
import com.zcm.hp.service.StockService;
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
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock> implements StockService {

    @Resource
    StockMapper stockMapper;

    @Override
    public void updateByIds(Stock stock) {
        stockMapper.updateByIds(stock);
    }
}
