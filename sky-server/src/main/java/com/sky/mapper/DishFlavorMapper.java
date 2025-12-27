package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface DishFlavorMapper {
    /**
     * 根据菜品Id查询对应的口味数据
     * @param id
     * @return
     */
    @Select("select * from dish_flavor where dish_id =#{dishId}")
    List<DishFlavor> getByDishId(Integer id);

    /**
     * 批量插入口味数据
     * @param dishFlavors
     */
    void insertBatch(List<DishFlavor> dishFlavors);

    /**
     * 根据菜品id删除对应口味数据
     * @param dishId
     */
    @Select("delete from dish_flavor where dish_id=#{dishId}")
    void deleteByDishId(Long dishId);

    // 原代码（参数是Integer）：
// List<DishFlavor> getByDishId(Integer dishId);

    // 修改后：
    List<DishFlavor> getByDishId(Long dishId);
}
