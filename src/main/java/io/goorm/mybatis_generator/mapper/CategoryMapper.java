package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Category;
import java.util.List;

public interface CategoryMapper {
    // 기본 CRUD
    int insert(Category category);
    Category selectByPrimaryKey(Long categoryId);
    int updateByPrimaryKey(Category category);
    int deleteByPrimaryKey(Long categoryId);
    List<Category> selectAll();

    // 커스텀 메서드 - 단순 로직
    List<Category> findActiveCategories();
    List<Category> findByParentId(Long parentId);
    Category findByCategoryCode(String categoryCode);
    int countByParentId(Long parentId);
}