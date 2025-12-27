package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {
/**
 * 新增菜品和对应的口味
 */
    public void saveWithFlavor(DishDTO dishDTO);
//菜品分页查询
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);
//菜品批量删除
    void deleteBatch(List<Long> ids);
    //根据id查询菜品和对应口味数据
    DishVO getByIdwithFlavor(Long id);
   // 修改菜品信息
    void updateWithFlavors(DishDTO dishDTO);
//菜品起售和停售
    void startOrStop(Integer status, Long id);
    /**
     * 根据条件查询对应菜品和口味信息
     * @param dish
     * @return
     */
    List<DishVO> listWithFlavor(Dish dish);
    //根据分类id查询菜品
    List<Dish> list(Long categoryId);
}
