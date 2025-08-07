//package com.raven.springbootmanytomany.test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//public class UserServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @InjectMocks
//    private UserService userService;
//
//    @BeforeEach
//    public void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    public void testGetUserByName() {
//        // Arrange
//        String userName = "John";
//        User mockUser = new User(1L, "John");
//        when(userRepository.findByName(userName)).thenReturn(mockUser);
//
//        // Act
//        User user = userService.getUserByName(userName);
//
//        // Assert
//        assertEquals("John", user.getName());
//        assertEquals(1L, user.getId());
//    }
//}
