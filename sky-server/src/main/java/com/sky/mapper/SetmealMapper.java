package com.sky.mapper;

import com.sky.entity.Setmeal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealMapper {
    //void insert(Setmeal setmeal);
        // 核心方法：根据套餐ID查询套餐（购物车需要套餐名称、图片、价格）
        @Select("SELECT id, name, image, price FROM setmeal WHERE id = #{id}")
        Setmeal getById(Long id);


    /**
     * 动态条件查询套餐
     * @param setmeal
     * @return
     */
    List<Setmeal> list(Setmeal setmeal);
    }
