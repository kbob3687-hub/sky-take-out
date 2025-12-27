package com.sky.mapper;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {
    List<ShoppingCartDTO> getShoppingCartList(ShoppingCart shoppingCart);

    /**
     * 根据id修改商品数量
     * @param shoppingCart
     */
    //TODO
    @Update("UPDATE shopping_cart SET number = #{number} WHERE id = #{id}")
    void updateById(ShoppingCart shoppingCart);
    /**
     * 插入购物车数据
     * @param shoppingCart 购物车实体（包含要插入的字段值）
     */ // 修正：规范Javadoc注释格式
    @Insert("INSERT INTO shopping_cart (" + // 修正：用+拼接多行SQL，确保字符串闭合
            "name, user_id, dish_id, setmeal_id, dish_flavor, " +
            "number, amount, image, create_time" + // 修正：补全create_time字段
            ") VALUES (" +
            "#{name}, #{userId}, #{dishId}, #{setmealId}, #{dishFlavor}, " +
            "#{number}, #{amount}, #{image}, #{createTime}" + // 修正：补全createTime参数
            ")")
    void insert(ShoppingCart shoppingCart);
}
//------------------------------------------------------------------------