package com.zcm.usermanagementsystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zcm.usermanagementsystem.domain.UserTail;
import com.zcm.usermanagementsystem.mapper.UserTailMapper;
import com.zcm.usermanagementsystem.service.UserTailService;
import org.springframework.stereotype.Service;

@Service
public class UserTailServiceImpl extends ServiceImpl<UserTailMapper, UserTail> implements UserTailService {
}
