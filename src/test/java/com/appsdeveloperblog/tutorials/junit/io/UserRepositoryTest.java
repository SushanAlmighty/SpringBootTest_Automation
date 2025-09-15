package com.appsdeveloperblog.tutorials.junit.io;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    TestEntityManager testEntityManager;

    @Autowired
    UsersRepository usersRepository;

    private UserEntity user1, user2;

    @BeforeEach
    void setup(){
        user1 = new UserEntity();
        user1.setFirstName("Sushan");
        user1.setLastName("Kuchroo");
        user1.setEmail("sushankuchroo@gmail.com");
        user1.setUserId(UUID.randomUUID().toString());
        user1.setEncryptedPassword("123e4r5t6y78");
        testEntityManager.persistAndFlush(user1);

        user2 = new UserEntity();
        user2.setFirstName("Sushan2");
        user2.setLastName("Kuchroo2");
        user2.setEmail("sushankuchroo2@gmail.com");
        user2.setUserId(UUID.randomUUID().toString());
        user2.setEncryptedPassword("123e4r5t6y782");
        testEntityManager.persistAndFlush(user2);
    }

    @Test
    void testFindByEmail_whenGivenCorrectEmail_returnsUserEntity(){

        // Arrange
        // Act
        UserEntity storedUser = usersRepository.findByEmail(user1.getEmail());

        // Assert
        Assertions.assertEquals(user1.getEmail(), storedUser.getEmail(), "Returned email address doesn't match the expected value");
    }

    @Test
    void testFindByUserId_whenGivenCorrectEmail_returnsUserEntity(){

        // Arrange
        // Act
        UserEntity storedUser = usersRepository.findByUserId(user2.getUserId());

        // Assert
        Assertions.assertEquals(user2.getUserId(), storedUser.getUserId(), "Returned User Id doesn't match the expected value");
    }

    @Test
    void testFindUsersWithEmailEndsWith_whenGiveEmailDomain_returnsUsersWithGivenDomain(){

        // Arrange
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(UUID.randomUUID().toString());
        userEntity.setEmail("test@test.com");
        userEntity.setEncryptedPassword("12345ty6542");
        userEntity.setFirstName("QA");
        userEntity.setLastName("test");
        testEntityManager.persistAndFlush(userEntity);

        String emailDomainName = "@test.com";

        // Act
        List<UserEntity> users = usersRepository.findUsersWithEmailEndingWith(emailDomainName);

        // Assert
        Assertions.assertEquals(1, users.size(), "There should be only one user in the list");
        Assertions.assertTrue(users.getFirst().getEmail().endsWith(emailDomainName));
    }

}
