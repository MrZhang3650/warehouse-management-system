package com.zcm.usermanagementsystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zcm.usermanagementsystem.domain.QueryParam;
import com.zcm.usermanagementsystem.domain.UserTail;
import com.zcm.usermanagementsystem.mapper.UserTailMapper;
import com.zcm.usermanagementsystem.service.UserTailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.zcm.usermanagementsystem.utils.Result;

import java.util.HashMap;
import java.util.List;

@RequestMapping("/userTail")
@RestController
@CrossOrigin
public class UserTailController {

    @Autowired
    private UserTailService userTailService;

    @Autowired
    UserTailMapper userTailMapper;

    /**
     * 查询所有
     * @return
     */
    @GetMapping("/list")
    public Result list(){
        List<UserTail> userTails = userTailService.list();
        return Result.success(userTails);
    }

    /**
     * 新增
     * @param userTail
     * @return
     */
    @GetMapping("/saves")
    public Result saves(UserTail userTail){
        return userTailService.save(userTail)?Result.success():Result.fail();
    }

    /**
     * 修改
     * @param userTail
     * @return
     */
    @PostMapping("/update")
    public Result update(@RequestBody UserTail userTail) {
        return userTailService.updateById(userTail)?
                Result.success():Result.fail();
    }

    /**
     * 删除
     * @param id
     * @return
     */
    @GetMapping("/del")
    public Result del(@RequestParam Integer id) {
        return userTailService.removeById(id)?Result.success():Result.fail();
    }

    /**
     * 批量删除
     * @param ids
     * @return
     */
    @PostMapping("/delAllSelect")
    public boolean delAllSelect(List<Long> ids){
        return userTailService.removeByIds(ids);
    }

    /**
     * 逻辑删除，将状态改为S
     * @param id
     * @return
     */
    @GetMapping("/delete")
    public Result delete(@RequestParam Integer id) {
        //根据id得到该对象
        UserTail byId = userTailService.getById(id);
        byId.setStatus("S");
        //再执行修改操作
        return userTailService.updateById(byId)?Result.success():Result.fail();
    }

    /**
     * 新增或者修改
     * @param userTail
     * @return
     */
    @PostMapping("/saveOrMod")
    public Result saveOrMod(@RequestBody UserTail userTail) {
        return userTailService.saveOrUpdate(userTail)?
                Result.success():Result.fail();
    }

    /**
     * 分页查询
     * @param queryParam
     * @return
     */
    @PostMapping("/listPage")
    public Result listPage(@RequestBody QueryParam queryParam) {
        // 条件分页查询
        //IPage<T> page(IPage<T> page, Wrapper<T> queryWrapper);
        //获取从前端传递的查询参数(三个参数的动态模糊查询)
        HashMap param = queryParam.getParam();
        String name = (String) param.get("name");
        String address = (String) param.get("address");
        String phone = (String) param.get("phone");
        //准备page参数
        Page<UserTail> userTailPage = new Page<>();
        //设置页码以及size
        userTailPage.setCurrent(queryParam.getPageNum());
        userTailPage.setSize(queryParam.getPageSize());
        //查询参数设置
        QueryWrapper<UserTail> queryWrapper = new QueryWrapper<>();
        // 设置指定字段的 LIKE 条件
        //like(R column, Object val)
        //如果前端传递的name不为空，则查询name
        if(StringUtils.isNotBlank(name) && !"null".equals(name)){
            queryWrapper.like("name",name);
        }
        //如果前端传递的storeId不为空，则查询storeId
        if(StringUtils.isNotBlank(address) && !"null".equals(address)){
            queryWrapper.like("storeId",address);
        }
        //如果前端传递的phone不为空，则查询phone
        if(StringUtils.isNotBlank(phone) && !"null".equals(phone)){
            queryWrapper.like("phone",phone);
        }
        //执行查询得到结果
        Page<UserTail> result = userTailService.page(userTailPage, queryWrapper);
        System.out.println(result.getTotal());
        //返回数据
        return Result.success(result.getRecords(),result.getTotal());
    }
}
