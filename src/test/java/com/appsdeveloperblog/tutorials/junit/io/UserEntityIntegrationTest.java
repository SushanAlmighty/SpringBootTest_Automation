package com.appsdeveloperblog.tutorials.junit.io;


import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.security.core.userdetails.User;

import java.util.UUID;

@DataJpaTest
public class UserEntityIntegrationTest {

    @Autowired
    private TestEntityManager testEntityManager;

    private UserEntity userEntity;

    @BeforeEach
    void setup(){
        userEntity = new UserEntity();
        userEntity.setUserId(UUID.randomUUID().toString());
        userEntity.setFirstName("Sushan");
        userEntity.setLastName("Kuchroo");
        userEntity.setEmail("sushankuchroo@gmail.com");
        userEntity.setEncryptedPassword("12345678");
    }

    @Test
    void testUserEntity_whenValidUserDetailsProvided_shouldReturnStoredUserDetails(){

        //Arrange

        //Act
        UserEntity storedUserEntity = testEntityManager.persistAndFlush(userEntity);

        //Assert
        Assertions.assertTrue(storedUserEntity.getId() > 0);
        Assertions.assertEquals(userEntity.getUserId(), storedUserEntity.getUserId());
        Assertions.assertEquals(userEntity.getFirstName(), storedUserEntity.getFirstName());
        Assertions.assertEquals(userEntity.getLastName(), storedUserEntity.getLastName());
        Assertions.assertEquals(userEntity.getEmail(), storedUserEntity.getEmail());
        Assertions.assertEquals(userEntity.getEncryptedPassword(), storedUserEntity.getEncryptedPassword());

    }

    @Test
    void testUserEntity_whenFirstNameIsTooLong_shouldThrowException(){

        // Arrange
        userEntity.setFirstName("sdfgyhujikolkjhgfcxbdslfdjefjdsfkjldfskjdskjfioadfghiad");

        // Act && Assert
        Assertions.assertThrows(PersistenceException.class, () -> testEntityManager.persistAndFlush(userEntity),
                "Expected a Persistence Exception to be thrown");
    }

    @Test
    void testUserEntity_whenExistingUserIdProvided_shouldThrowException(){

        // Arrange
        UserEntity userEntity2 = new UserEntity();
        userEntity2.setId(userEntity.getId());
        userEntity2.setFirstName("Sushan2");
        userEntity2.setLastName("Kuchroo2");
        userEntity2.setEmail("sushankuchroo2@gmail.com");
        userEntity2.setEncryptedPassword("123456782");

        // Act
        testEntityManager.persistAndFlush(userEntity);

        // Act && Assert
        Assertions.assertThrows(PersistenceException.class, () -> testEntityManager.persistAndFlush(userEntity2),
                "Expected a Persistence Exception to be thrown");
    }
}
