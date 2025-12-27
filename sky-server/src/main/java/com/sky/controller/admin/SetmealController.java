
package com.sky.controller.admin;

import com.sky.entity.Setmeal;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class SetmealController {
    @Autowired
    private SetmealService setmealService;

    @GetMapping("/list")
    @ApiOperation("根据分类id查询套餐")
    @Cacheable(value = "setmealCache", key = "'setmeal_'+#categoryId")
    public Result<List<Setmeal>> list(@RequestParam("categoryId") Long categoryId) {
        List<Setmeal> list = setmealService.listByCategoryId(categoryId);
        return Result.success(list);
    }}