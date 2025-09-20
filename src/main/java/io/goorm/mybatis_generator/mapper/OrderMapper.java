package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.Order;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface OrderMapper {
    // 기본 CRUD
    int insert(Order order);
    Order selectByPrimaryKey(Long orderId);
    int updateByPrimaryKey(Order order);
    int deleteByPrimaryKey(Long orderId);
    List<Order> selectAll();

    // 커스텀 메서드 - 복합 로직
    List<Order> findByUserId(Long userId);
    List<Order> findByStatus(String orderStatus);
    Order findByOrderNumber(String orderNumber);
    List<Order> findByUserIdWithUserInfo(Long userId);
    List<Order> findByAmountRange(BigDecimal minAmount, BigDecimal maxAmount);
    int countByDateRange(LocalDate startDate, LocalDate endDate);
    BigDecimal getTotalAmountByUserId(Long userId);
}