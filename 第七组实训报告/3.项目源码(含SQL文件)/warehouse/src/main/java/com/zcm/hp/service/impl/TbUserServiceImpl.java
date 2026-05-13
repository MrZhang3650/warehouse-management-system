package com.zcm.hp.service.impl;

import com.zcm.hp.bean.TbUser;
import com.zcm.hp.mapper.TbUserMapper;
import com.zcm.hp.service.TbUserService;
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
public class TbUserServiceImpl extends ServiceImpl<TbUserMapper, TbUser> implements TbUserService {
    @Resource
    TbUserMapper tbUserMapper;

    @Override
    public TbUser getByAccount(String account) {
        return tbUserMapper.getByAccount(account);
    }
}
