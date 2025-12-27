package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

/**
 *
 * 菜品管理
 */
@RestController
@RequestMapping("/admin/dish")
@Slf4j
public class DishController {
    @Autowired
    private DishService dishservice;
    @Autowired
    private DishService dishService;
@Autowired
private RedisTemplate  redisTemplate;

    @PostMapping
    @ApiOperation("新增菜品")
    public Result save(@RequestBody DishDTO dishDTO){
        log.info("新增菜品:{}",dishDTO);
        dishservice.saveWithFlavor(dishDTO);
        String key="dish_"+dishDTO.getCategoryId();
    cleanCache(key);
        return Result.success();
    }
    @GetMapping("/page")
    @ApiOperation("菜品分页查询")
    //TODO为啥query请求不需要加requestbody注解
    public Result<PageResult> findAll(DishPageQueryDTO dishPageQueryDTO){
        log.info("菜品分页查询:{}",dishPageQueryDTO);
        PageResult pageResult=dishservice.pageQuery(dishPageQueryDTO);
        return Result.success(pageResult);
    }
    @DeleteMapping
    @ApiOperation("删除菜品")
    //springMVC自动解析字符串ids并把里面的每一个id拿出来
    public Result delet(@RequestParam List<Long> ids){
        log.info("删除菜品：{}",ids);
        dishService.deleteBatch(ids);
     cleanCache("dish_*");
        return Result.success();
    }
    @GetMapping("/{id}")
    @ApiOperation("根据id查询菜品")
    public Result findById(@PathVariable Long id){
        log.info("根据id查询菜品:{}",id);
        DishVO dishvo=dishService.getByIdwithFlavor(id);
        return Result.success(dishvo);
    }
    @PutMapping
    @ApiOperation("修改菜品信息")
    public Result update(@RequestBody DishDTO dishDTO) {
        log.info("修改菜品信息:{}", dishDTO);
        dishService.updateWithFlavors(dishDTO);
        Set key = redisTemplate.keys("dish_*");
        redisTemplate.delete(key);
        return Result.success();
    }

        @PostMapping("/status/{status}")
        @ApiOperation("菜品起售停售")
        public Result<String> startOnStop (@PathVariable Integer status, Long id){
            dishService.startOrStop(status,id);
            Set key = redisTemplate.keys("dish_*");
            redisTemplate.delete(key);
            return Result.success();
        }


/**
 * 根据分类id查询菜品
 */
        @GetMapping("/list")
        @ApiOperation("根据分类id查询菜品")
        @PostMapping
public Result <List<Dish>>list(Long category){
            List<Dish>list=dishService.list(category);
            return Result.success(list);
    }
private void cleanCache(String patern){
    Set key = redisTemplate.keys(patern);
    redisTemplate.delete(key);
}
}









