package com.test_junit_1;

import com.test_junit_1.entity.User;
import com.test_junit_1.repository.UserRepository;
import com.test_junit_1.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    //Mock
    @Mock
    private UserRepository mockRepository;

    //InjectMocks
    @InjectMocks
    private UserService userService;

    //Test
    @Test
    void testGetUserNameById_Found(){
        when(mockRepository.findById(1)).thenReturn(Optional.of(new User(1, "Nitin")));

        assertEquals("Nitin", userService.getUserNameById(1));

        verify(mockRepository, times(1)).findById(1);
    }

    @Test
    void testGetUserNameById_NotFound(){
        when(mockRepository.findById(100)).thenReturn(Optional.empty());

        assertEquals("Unknown User", userService.getUserNameById(100));
    }
}
