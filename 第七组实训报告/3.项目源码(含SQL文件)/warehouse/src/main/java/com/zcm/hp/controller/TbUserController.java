package com.zcm.hp.controller;


import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zcm.hp.bean.TbUser;
import com.zcm.hp.common.DataGridView;
import com.zcm.hp.common.ResultObj;
import com.zcm.hp.service.TbUserService;
import com.zcm.hp.vo.UserVo;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.security.SecureRandom;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zcm
 * @since 2025-05-25
 */
@RestController
@RequestMapping("/user")
public class TbUserController {
    @Resource
    private TbUserService tbUserService;

    /*查询用户*/
    @RequestMapping("loadAllUser")
    public DataGridView loadAllUser(UserVo userVo){
        IPage<TbUser> page = new Page<>(userVo.getPage(),userVo.getLimit());
        QueryWrapper<TbUser> queryWrapper = new QueryWrapper();
        queryWrapper.like(StringUtils.isNotBlank(userVo.getName()),"name",userVo.getName());
        queryWrapper.like(StringUtils.isNotBlank(userVo.getAccount()),"account",userVo.getAccount());
        queryWrapper.eq(StringUtils.isNotBlank(userVo.getSex()),"sex",userVo.getSex());
        tbUserService.page(page,queryWrapper);
        return new DataGridView(page.getTotal(),page.getRecords());
    }

    //生成16位随机盐值
//    public static byte[] generateSalt() {
//        byte[] salt = new byte[16]; // 16字节 = 128位
//        SecureRandom random = new SecureRandom();
//        random.nextBytes(salt);
//        return salt;
//    }

    @RequestMapping("addUser")
    public ResultObj addUser(UserVo userVo){
        try{
            String account = userVo.getAccount();
            TbUser user = tbUserService.getByAccount(account);
            if(null != user){
                return ResultObj.ADD_ERROR_EXIST;
            }
            //设置盐
            String salt = IdUtil.simpleUUID().toUpperCase();
            userVo.setSalt(salt);
            //设置密码
            userVo.setPassword(new Md5Hash(userVo.getPassword(),salt,2).toString());
            //设置性别
            String sex = userVo.getSex()=="1"?"男":"女";
            userVo.setSex(sex);
            tbUserService.save(userVo);
            return ResultObj.ADD_SUCCESS;
        }catch (Exception e){
            e.printStackTrace();
            return ResultObj.ADD_ERROR;
        }
    }

    @RequestMapping("updateUser")
    public ResultObj updateUser(UserVo userVo){
        try {
            String salt = tbUserService.getById(userVo.getUserId()).getSalt();
            userVo.setPassword(new Md5Hash(userVo.getPassword(),salt,2).toString());

//            //设置性别
            String sex = "1".equals(userVo.getSex())?"男":"女";
            userVo.setSex(sex);
            tbUserService.updateById(userVo);
            return ResultObj.UPDATE_SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ResultObj.UPDATE_ERROR;
        }
    }
    @RequestMapping("deleteUser")
    public ResultObj deleteUser(Integer id){
        try {
            this.tbUserService.removeById(id);
            return ResultObj.DELETE_SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ResultObj.DELETE_ERROR;
        }
    }
}

