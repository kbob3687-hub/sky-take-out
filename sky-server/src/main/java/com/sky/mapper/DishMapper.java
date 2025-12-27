package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {
    /**
     * 根据分类Id查询菜品数量
     * @Param categoryId
     * @return
     */
    @Select("select count(id) from dish where category_id=#{categoryId}")
    Integer getDishCount(Long categoryId);

    /**
     * 插入菜品
     * @param dish
     */
    @AutoFill(value= OperationType.INSERT)
    void insert(Dish dish);

    Page<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    @Select("select *from dish where id=#{id}")
    Dish getById(Long Id);

    /**
     * 根据id动态修改菜品
     * @param dish
     */
    @AutoFill(value= OperationType.UPDATE)
    void update(Dish dish);

    /**
     * 根据主键删除菜品数据
     * @param id
     */
    @Select("delete from dish where id=#{id}")
    void deleteById(Long id);

    List<Dish> list(Dish dish);
}
