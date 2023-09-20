package de.navinside.repository;

import de.navinside.model.Account;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"test","default"})
public class AccountControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    private AccountRepository accountRepository;

    // Here we do not test all cases but only error cases we don't want to allow as they are often not tested/weren't implemented

    @Test
    @WithMockUser(username = "admin", authorities = "manager")
    public void showAccounts() throws Exception {

        mvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(view().name("list_accounts"));

        verify(accountRepository, times(1)).findAll();

    }

    @Test
    @WithMockUser(username = "admin", authorities = "manager")
    public void createAccount() throws Exception {
        System.out.println("Tee");
        mvc.perform(get("/accounts/new"))
                .andExpect(view().name("new_account"));

        mvc.perform(post("/accounts/new")
                        .with(csrf())
                .param("name", "M")
                .param("username", "M")
                .param("password", "123")
                .param("role", "keineRolle"));
                //.andExpect(view().name("new_account"))
                //.andExpect(model().attributeExists("accounts"));

        //verify(accountRepository, times(0)).save(any());
    }






}
