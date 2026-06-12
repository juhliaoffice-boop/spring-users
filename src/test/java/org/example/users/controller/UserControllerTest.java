package org.example.users.controller;

import org.example.users.model.User;
import org.example.users.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(UserController.class)
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    public void getUsersShouldReturnList() throws Exception {
        when(userService.getUsers(null)).thenReturn(List.of(new User()));
        mockMvc.perform(get("/users")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
    }

    @Test
    public void getUsersWithoutCreditCardShouldReturnList() throws Exception {
        when(userService.getUsers(false)).thenReturn(List.of(new User()));
        mockMvc.perform(get("/users")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
    }

    @Test
    public void createUserShouldReturnStatusCreated() throws Exception {
        User user = new User();
        when(userService.createUser(user)).thenReturn(new User());

        mockMvc.perform(MockMvcRequestBuilders.post("/users").contentType(MediaType.APPLICATION_JSON)
//   valid json:     {"username": "jamessmith","password": "Password123","email": "james.smith@gmails.com","doB": "1990-05-15","creditCard": "1234567890123456"}
                        .content("{\"username\": \"jamessmith\",\"password\": \"Password123\",\"email\": \"james.smith@gmails.com\"," +
                                "\"doB\": \"1990-05-15\",\"creditCard\": \"1234567890123456\"}\n"))
                .andExpect(status().isCreated());

    }

    @Test
    void createUserInvalidInputShouldReturnBadRequest() throws Exception {
        User user = new User();
        when(userService.createUser(user)).thenReturn(new User());

        mockMvc.perform(MockMvcRequestBuilders.post("/users").contentType(MediaType.APPLICATION_JSON)
//   invalid   json:  {"username": "jamessmith2","password": "Password1232","email": "james.smith2.gmails.com","doB": "1992-05-15","creditCard": "5678901234561234"}
                        .content("{\"username\": \"jamessmith2\",\"password\": \"Password1232\",\"email\": \"james.smith2.gmails.com\"," +
                                "\"doB\": \"1992-05-15\",\"creditCard\": \"5678901234561234\"}"))
                .andExpect(status().isBadRequest());

    }

}
