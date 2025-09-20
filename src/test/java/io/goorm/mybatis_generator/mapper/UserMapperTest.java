package io.goorm.mybatis_generator.mapper;

import io.goorm.mybatis_generator.domain.User;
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
@DisplayName("UserMapper 단순 로직 테스트")
class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    @DisplayName("사용자 생성 및 조회 테스트")
    void testInsertAndSelectUser() {
        // Given
        User user = new User();
        user.setUsername("newuser");
        user.setEmail("newuser@example.com");
        user.setPassword("password123");
        user.setFullName("새로운 사용자");
        user.setStatus("ACTIVE");

        // When
        int insertResult = userMapper.insert(user);
        User foundUser = userMapper.selectByPrimaryKey(user.getUserId());

        // Then
        assertThat(insertResult).isEqualTo(1);
        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getUsername()).isEqualTo("newuser");
        assertThat(foundUser.getEmail()).isEqualTo("newuser@example.com");
        assertThat(foundUser.getFullName()).isEqualTo("새로운 사용자");
    }

    @Test
    @DisplayName("이메일로 사용자 검색 테스트")
    void testFindByEmail() {
        // Given
        String email = "test1@example.com";

        // When
        User user = userMapper.findByEmail(email);

        // Then
        assertThat(user).isNotNull();
        assertThat(user.getEmail()).isEqualTo(email);
        assertThat(user.getUsername()).isEqualTo("testuser1");
        assertThat(user.getFullName()).isEqualTo("테스트유저1");
    }

    @Test
    @DisplayName("활성 사용자 목록 조회 테스트")
    void testFindActiveUsers() {
        // When
        List<User> activeUsers = userMapper.findActiveUsers();

        // Then
        assertThat(activeUsers).isNotEmpty();
        assertThat(activeUsers).allMatch(user -> "ACTIVE".equals(user.getStatus()));
        assertThat(activeUsers.size()).isGreaterThanOrEqualTo(2); // 테스트 데이터에 2명 있음
    }

    @Test
    @DisplayName("상태별 사용자 수 카운트 테스트")
    void testCountByStatus() {
        // Given
        String status = "ACTIVE";

        // When
        int count = userMapper.countByStatus(status);

        // Then
        assertThat(count).isGreaterThanOrEqualTo(2); // 테스트 데이터에 2명 있음
    }

    @Test
    @DisplayName("전체 사용자 목록 조회 테스트")
    void testSelectAll() {
        // When
        List<User> allUsers = userMapper.selectAll();

        // Then
        assertThat(allUsers).isNotEmpty();
        assertThat(allUsers.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("사용자 업데이트 테스트")
    void testUpdateUser() {
        // Given
        User user = userMapper.findByEmail("test1@example.com");
        String originalFullName = user.getFullName();
        String newFullName = "업데이트된 이름";

        // When
        user.setFullName(newFullName);
        int updateResult = userMapper.updateByPrimaryKey(user);
        User updatedUser = userMapper.selectByPrimaryKey(user.getUserId());

        // Then
        assertThat(updateResult).isEqualTo(1);
        assertThat(updatedUser.getFullName()).isEqualTo(newFullName);
        assertThat(updatedUser.getFullName()).isNotEqualTo(originalFullName);
    }

    @Test
    @DisplayName("사용자 삭제 테스트")
    void testDeleteUser() {
        // Given
        User user = new User();
        user.setUsername("deleteuser");
        user.setEmail("delete@example.com");
        user.setPassword("password123");
        user.setFullName("삭제될 사용자");
        user.setStatus("ACTIVE");
        userMapper.insert(user);
        Long userId = user.getUserId();

        // When
        int deleteResult = userMapper.deleteByPrimaryKey(userId);
        User deletedUser = userMapper.selectByPrimaryKey(userId);

        // Then
        assertThat(deleteResult).isEqualTo(1);
        assertThat(deletedUser).isNull();
    }
}