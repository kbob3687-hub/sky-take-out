package com.sky.service.impl;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.service.CategoryService;

import java.util.List;

public class CategoryServiceimpl implements CategoryService {

    @Override
    public void save(CategoryDTO categoryDTO) {

    }



    @Override
    public PageResult pageQuery(CategoryPageQueryDTO queryDTO) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public void update(CategoryDTO categoryDTO) {

    }

    @Override
    public void startOrStop(Integer status, Long id) {

    }

    @Override
    public List<Category> list(Integer type) {
        return List.of();
    }
}
