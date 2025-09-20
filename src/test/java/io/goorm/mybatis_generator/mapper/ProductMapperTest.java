package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.annotation.Rollback;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@MybatisTest
@ActiveProfiles("test")
@Transactional
@Rollback
@DisplayName("ProductMapper 복합 로직 테스트")
class ProductMapperTest {

    @Autowired
    private ProductMapper productMapper;

    @Test
    @DisplayName("상품 생성 및 조회 테스트")
    void testInsertAndSelectProduct() {
        // Given
        Product product = new Product();
        product.setCategoryId(1L);
        product.setBrandId(1L);
        product.setProductName("테스트 상품");
        product.setProductCode("TEST001");
        product.setDescription("테스트 상품 설명");
        product.setPrice(new BigDecimal("500000"));
        product.setIsActive(true);
        product.setIsFeatured(false);

        // When
        int insertResult = productMapper.insert(product);
        Product foundProduct = productMapper.selectByPrimaryKey(product.getProductId());

        // Then
        assertThat(insertResult).isEqualTo(1);
        assertThat(foundProduct).isNotNull();
        assertThat(foundProduct.getProductName()).isEqualTo("테스트 상품");
        assertThat(foundProduct.getProductCode()).isEqualTo("TEST001");
        assertThat(foundProduct.getPrice()).isEqualByComparingTo(new BigDecimal("500000"));
    }

    @Test
    @DisplayName("가격 범위로 상품 검색 테스트")
    void testFindByPriceRange() {
        // Given
        BigDecimal minPrice = new BigDecimal("500000");
        BigDecimal maxPrice = new BigDecimal("1500000");

        // When
        List<Product> products = productMapper.findByPriceRange(minPrice, maxPrice);

        // Then
        assertThat(products).isNotEmpty();
        assertThat(products).allMatch(product ->
            product.getPrice().compareTo(minPrice) >= 0 &&
            product.getPrice().compareTo(maxPrice) <= 0
        );
        // 테스트 데이터에서 갤럭시(1,000,000), 아이폰(1,200,000)이 해당됨
        assertThat(products.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("카테고리별 상품 조회 (브랜드 조인) 테스트")
    void testFindByCategoryWithBrand() {
        // Given
        Long categoryId = 1L; // 전자제품

        // When
        List<Product> products = productMapper.findByCategoryWithBrand(categoryId);

        // Then
        assertThat(products).isNotEmpty();
        assertThat(products).allMatch(product -> product.getCategoryId().equals(categoryId));
        assertThat(products).allMatch(product -> product.getCategoryName() != null);
        assertThat(products).allMatch(product -> product.getBrandName() != null);

        // 테스트 데이터에서 전자제품 카테고리에 갤럭시, 아이폰이 있음
        assertThat(products.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("인기 상품 조회 테스트")
    void testFindPopularProducts() {
        // Given
        // 먼저 featured 상품을 만들어야 함
        Product featuredProduct = new Product();
        featuredProduct.setCategoryId(1L);
        featuredProduct.setBrandId(1L);
        featuredProduct.setProductName("인기 상품");
        featuredProduct.setProductCode("POPULAR001");
        featuredProduct.setPrice(new BigDecimal("800000"));
        featuredProduct.setIsActive(true);
        featuredProduct.setIsFeatured(true);
        productMapper.insert(featuredProduct);

        int limit = 5;

        // When
        List<Product> popularProducts = productMapper.findPopularProducts(limit);

        // Then
        assertThat(popularProducts).isNotEmpty();
        assertThat(popularProducts).allMatch(product -> product.getIsFeatured().equals(true));
        assertThat(popularProducts).allMatch(product -> product.getIsActive().equals(true));
        assertThat(popularProducts.size()).isLessThanOrEqualTo(limit);
    }

    @Test
    @DisplayName("복합 조건 상품 검색 테스트")
    void testFindByMultipleConditions() {
        // Given
        Long categoryId = 1L; // 전자제품
        Long brandId = 1L; // 삼성
        BigDecimal minPrice = new BigDecimal("500000");
        BigDecimal maxPrice = new BigDecimal("1500000");

        // When
        List<Product> products = productMapper.findByMultipleConditions(categoryId, brandId, minPrice, maxPrice);

        // Then
        assertThat(products).isNotEmpty();
        assertThat(products).allMatch(product -> product.getCategoryId().equals(categoryId));
        assertThat(products).allMatch(product -> product.getBrandId().equals(brandId));
        assertThat(products).allMatch(product ->
            product.getPrice().compareTo(minPrice) >= 0 &&
            product.getPrice().compareTo(maxPrice) <= 0
        );
        assertThat(products).allMatch(product -> product.getCategoryName() != null);
        assertThat(products).allMatch(product -> product.getBrandName() != null);
    }

    @Test
    @DisplayName("전체 상품 목록 조회 테스트")
    void testSelectAll() {
        // When
        List<Product> allProducts = productMapper.selectAll();

        // Then
        assertThat(allProducts).isNotEmpty();
        assertThat(allProducts).allMatch(product -> product.getIsActive().equals(true));
        assertThat(allProducts.size()).isGreaterThanOrEqualTo(3); // 테스트 데이터에 3개 있음
    }

    @Test
    @DisplayName("상품 업데이트 테스트")
    void testUpdateProduct() {
        // Given
        List<Product> products = productMapper.selectAll();
        Product product = products.get(0);
        String originalName = product.getProductName();
        String newName = "업데이트된 상품명";
        BigDecimal newPrice = new BigDecimal("999999");

        // When
        product.setProductName(newName);
        product.setPrice(newPrice);
        int updateResult = productMapper.updateByPrimaryKey(product);
        Product updatedProduct = productMapper.selectByPrimaryKey(product.getProductId());

        // Then
        assertThat(updateResult).isEqualTo(1);
        assertThat(updatedProduct.getProductName()).isEqualTo(newName);
        assertThat(updatedProduct.getPrice()).isEqualByComparingTo(newPrice);
        assertThat(updatedProduct.getProductName()).isNotEqualTo(originalName);
    }

    @Test
    @DisplayName("상품 삭제 테스트")
    void testDeleteProduct() {
        // Given
        Product product = new Product();
        product.setCategoryId(1L);
        product.setBrandId(1L);
        product.setProductName("삭제될 상품");
        product.setProductCode("DELETE001");
        product.setPrice(new BigDecimal("100000"));
        product.setIsActive(true);
        product.setIsFeatured(false);
        productMapper.insert(product);
        Long productId = product.getProductId();

        // When
        int deleteResult = productMapper.deleteByPrimaryKey(productId);
        Product deletedProduct = productMapper.selectByPrimaryKey(productId);

        // Then
        assertThat(deleteResult).isEqualTo(1);
        assertThat(deletedProduct).isNull();
    }
}