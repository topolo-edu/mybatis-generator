package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Category;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.annotation.Rollback;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@MybatisTest
@ActiveProfiles("test")
@Transactional
@Rollback
@DisplayName("CategoryMapper 단순 로직 테스트")
class CategoryMapperTest {

    @Autowired
    private CategoryMapper categoryMapper;

    @Test
    @DisplayName("카테고리 생성 및 조회 테스트")
    void testInsertAndSelectCategory() {
        // Given
        Category category = new Category();
        category.setCategoryName("테스트 카테고리");
        category.setCategoryCode("TEST001");
        category.setDescription("테스트용 카테고리입니다");
        category.setDisplayOrder(1);
        category.setIsActive(true);

        // When
        int insertResult = categoryMapper.insert(category);
        Category foundCategory = categoryMapper.selectByPrimaryKey(category.getCategoryId());

        // Then
        assertThat(insertResult).isEqualTo(1);
        assertThat(foundCategory).isNotNull();
        assertThat(foundCategory.getCategoryName()).isEqualTo("테스트 카테고리");
        assertThat(foundCategory.getCategoryCode()).isEqualTo("TEST001");
        assertThat(foundCategory.getIsActive()).isTrue();
    }

    @Test
    @DisplayName("카테고리 코드로 검색 테스트")
    void testFindByCategoryCode() {
        // Given
        String categoryCode = "ELECTRONICS";

        // When
        Category category = categoryMapper.findByCategoryCode(categoryCode);

        // Then
        assertThat(category).isNotNull();
        assertThat(category.getCategoryCode()).isEqualTo(categoryCode);
        assertThat(category.getCategoryName()).isEqualTo("전자제품");
    }

    @Test
    @DisplayName("활성 카테고리 목록 조회 테스트")
    void testFindActiveCategories() {
        // When
        List<Category> activeCategories = categoryMapper.findActiveCategories();

        // Then
        assertThat(activeCategories).isNotEmpty();
        assertThat(activeCategories).allMatch(category -> category.getIsActive());
        assertThat(activeCategories.size()).isGreaterThanOrEqualTo(2); // 테스트 데이터에 2개 있음
    }

    @Test
    @DisplayName("부모 ID로 자식 카테고리 조회 테스트")
    void testFindByParentId() {
        // Given
        Long parentId = 1L; // 전자제품 카테고리

        // When
        List<Category> childCategories = categoryMapper.findByParentId(parentId);

        // Then
        assertThat(childCategories).allMatch(category -> category.getParentId().equals(parentId));
    }

    @Test
    @DisplayName("부모 ID별 자식 카테고리 수 카운트 테스트")
    void testCountByParentId() {
        // Given
        Long parentId = 1L;

        // When
        int count = categoryMapper.countByParentId(parentId);

        // Then
        assertThat(count).isGreaterThanOrEqualTo(0);
    }

    @Test
    @DisplayName("전체 카테고리 목록 조회 테스트")
    void testSelectAll() {
        // When
        List<Category> allCategories = categoryMapper.selectAll();

        // Then
        assertThat(allCategories).isNotEmpty();
        assertThat(allCategories.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("카테고리 업데이트 테스트")
    void testUpdateCategory() {
        // Given
        Category category = categoryMapper.findByCategoryCode("ELECTRONICS");
        String originalName = category.getCategoryName();
        String newName = "업데이트된 전자제품";

        // When
        category.setCategoryName(newName);
        int updateResult = categoryMapper.updateByPrimaryKey(category);
        Category updatedCategory = categoryMapper.selectByPrimaryKey(category.getCategoryId());

        // Then
        assertThat(updateResult).isEqualTo(1);
        assertThat(updatedCategory.getCategoryName()).isEqualTo(newName);
        assertThat(updatedCategory.getCategoryName()).isNotEqualTo(originalName);
    }

    @Test
    @DisplayName("카테고리 삭제 테스트")
    void testDeleteCategory() {
        // Given
        Category category = new Category();
        category.setCategoryName("삭제될 카테고리");
        category.setCategoryCode("DELETE001");
        category.setIsActive(true);
        categoryMapper.insert(category);
        Long categoryId = category.getCategoryId();

        // When
        int deleteResult = categoryMapper.deleteByPrimaryKey(categoryId);
        Category deletedCategory = categoryMapper.selectByPrimaryKey(categoryId);

        // Then
        assertThat(deleteResult).isEqualTo(1);
        assertThat(deletedCategory).isNull();
    }
}