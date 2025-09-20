package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductMapper {
    // 기본 CRUD
    int insert(Product product);
    Product selectByPrimaryKey(Long productId);
    int updateByPrimaryKey(Product product);
    int deleteByPrimaryKey(Long productId);
    List<Product> selectAll();

    // 커스텀 메서드 - 복합 로직
    List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
    List<Product> findByCategoryWithBrand(Long categoryId);
    List<Product> findPopularProducts(int limit);
    List<Product> findByMultipleConditions(Long categoryId, Long brandId, BigDecimal minPrice, BigDecimal maxPrice);
}