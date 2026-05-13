package com.zcm.hp.mapper;

import com.zcm.hp.bean.TbUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
public interface TbUserMapper extends BaseMapper<TbUser> {

    TbUser getByAccount(String account);
}
