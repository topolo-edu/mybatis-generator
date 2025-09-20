package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.User;
import java.util.List;

public interface UserMapper {
    // 기본 CRUD
    int insert(User user);
    User selectByPrimaryKey(Long userId);
    int updateByPrimaryKey(User user);
    int deleteByPrimaryKey(Long userId);
    List<User> selectAll();

    // 커스텀 메서드 - 단순 로직
    User findByEmail(String email);
    List<User> findActiveUsers();
    int countByStatus(String status);
}