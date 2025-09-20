package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Order;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.annotation.Rollback;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@MybatisTest
@ActiveProfiles("test")
@Transactional
@Rollback
@DisplayName("OrderMapper 복합 로직 테스트")
class OrderMapperTest {

    @Autowired
    private OrderMapper orderMapper;

    @Test
    @DisplayName("주문 생성 및 조회 테스트")
    void testInsertAndSelectOrder() {
        // Given
        Order order = new Order();
        order.setUserId(1L);
        order.setOrderNumber("ORD-001");
        order.setOrderStatus("PENDING");
        order.setPaymentStatus("PENDING");
        order.setSubtotal(new BigDecimal("100000"));
        order.setTaxAmount(new BigDecimal("10000"));
        order.setShippingAmount(new BigDecimal("3000"));
        order.setDiscountAmount(new BigDecimal("5000"));
        order.setTotalAmount(new BigDecimal("108000"));
        order.setCurrency("KRW");

        // When
        int insertResult = orderMapper.insert(order);
        Order foundOrder = orderMapper.selectByPrimaryKey(order.getOrderId());

        // Then
        assertThat(insertResult).isEqualTo(1);
        assertThat(foundOrder).isNotNull();
        assertThat(foundOrder.getOrderNumber()).isEqualTo("ORD-001");
        assertThat(foundOrder.getTotalAmount()).isEqualByComparingTo(new BigDecimal("108000"));
    }

    @Test
    @DisplayName("사용자 ID로 주문 조회 테스트")
    void testFindByUserId() {
        // Given
        Long userId = 1L;

        // When
        List<Order> orders = orderMapper.findByUserId(userId);

        // Then
        assertThat(orders).isNotEmpty();
        assertThat(orders).allMatch(order -> order.getUserId().equals(userId));
    }

    @Test
    @DisplayName("주문 상태로 조회 테스트")
    void testFindByStatus() {
        // Given
        String orderStatus = "PENDING";

        // When
        List<Order> orders = orderMapper.findByStatus(orderStatus);

        // Then
        assertThat(orders).allMatch(order -> order.getOrderStatus().equals(orderStatus));
    }

    @Test
    @DisplayName("주문 번호로 조회 테스트")
    void testFindByOrderNumber() {
        // Given
        String orderNumber = "ORD-20241201-001";

        // When
        Order order = orderMapper.findByOrderNumber(orderNumber);

        // Then
        assertThat(order).isNotNull();
        assertThat(order.getOrderNumber()).isEqualTo(orderNumber);
    }

    @Test
    @DisplayName("사용자 정보와 함께 주문 조회 테스트 (조인)")
    void testFindByUserIdWithUserInfo() {
        // Given
        Long userId = 1L;

        // When
        List<Order> orders = orderMapper.findByUserIdWithUserInfo(userId);

        // Then
        assertThat(orders).isNotEmpty();
        assertThat(orders).allMatch(order -> {
            return order.getUserId().equals(userId) &&
                   order.getUsername() != null &&
                   order.getUserEmail() != null;
        });
    }

    @Test
    @DisplayName("금액 범위로 주문 조회 테스트")
    void testFindByAmountRange() {
        // Given
        BigDecimal minAmount = new BigDecimal("50000");
        BigDecimal maxAmount = new BigDecimal("200000");

        // When
        List<Order> orders = orderMapper.findByAmountRange(minAmount, maxAmount);

        // Then
        assertThat(orders).allMatch(order -> {
            return order.getTotalAmount().compareTo(minAmount) >= 0 &&
                   order.getTotalAmount().compareTo(maxAmount) <= 0;
        });
    }

    @Test
    @DisplayName("날짜 범위별 주문 수 카운트 테스트")
    void testCountByDateRange() {
        // Given
        LocalDate startDate = LocalDate.now().minusDays(30);
        LocalDate endDate = LocalDate.now();

        // When
        int count = orderMapper.countByDateRange(startDate, endDate);

        // Then
        assertThat(count).isGreaterThanOrEqualTo(0);
    }

    @Test
    @DisplayName("사용자별 총 주문 금액 조회 테스트")
    void testGetTotalAmountByUserId() {
        // Given
        Long userId = 1L;

        // When
        BigDecimal totalAmount = orderMapper.getTotalAmountByUserId(userId);

        // Then
        assertThat(totalAmount).isNotNull();
        assertThat(totalAmount).isGreaterThanOrEqualTo(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("전체 주문 목록 조회 테스트")
    void testSelectAll() {
        // When
        List<Order> allOrders = orderMapper.selectAll();

        // Then
        assertThat(allOrders).isNotEmpty();
        assertThat(allOrders.size()).isGreaterThanOrEqualTo(1);
    }

    @Test
    @DisplayName("주문 업데이트 테스트")
    void testUpdateOrder() {
        // Given
        Order order = orderMapper.findByOrderNumber("ORD-20241201-001");
        String originalStatus = order.getOrderStatus();
        String newStatus = "CONFIRMED";

        // When
        order.setOrderStatus(newStatus);
        int updateResult = orderMapper.updateByPrimaryKey(order);
        Order updatedOrder = orderMapper.selectByPrimaryKey(order.getOrderId());

        // Then
        assertThat(updateResult).isEqualTo(1);
        assertThat(updatedOrder.getOrderStatus()).isEqualTo(newStatus);
        assertThat(updatedOrder.getOrderStatus()).isNotEqualTo(originalStatus);
    }

    @Test
    @DisplayName("주문 삭제 테스트")
    void testDeleteOrder() {
        // Given
        Order order = new Order();
        order.setUserId(1L);
        order.setOrderNumber("DELETE-001");
        order.setOrderStatus("PENDING");
        order.setPaymentStatus("PENDING");
        order.setSubtotal(new BigDecimal("50000"));
        order.setTotalAmount(new BigDecimal("50000"));
        orderMapper.insert(order);
        Long orderId = order.getOrderId();

        // When
        int deleteResult = orderMapper.deleteByPrimaryKey(orderId);
        Order deletedOrder = orderMapper.selectByPrimaryKey(orderId);

        // Then
        assertThat(deleteResult).isEqualTo(1);
        assertThat(deletedOrder).isNull();
    }
}