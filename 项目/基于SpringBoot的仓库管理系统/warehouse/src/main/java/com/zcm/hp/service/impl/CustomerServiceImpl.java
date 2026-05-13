package com.zcm.hp.service.impl;

import com.zcm.hp.bean.Customer;
import com.zcm.hp.mapper.CustomerMapper;
import com.zcm.hp.service.CustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

}
