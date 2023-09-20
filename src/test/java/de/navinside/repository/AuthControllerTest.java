package de.navinside.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"test","default"})
public class AuthControllerTest {

    @Autowired
    MockMvc mvc;


    @Test
    @WithMockUser(username = "admin", authorities = "manager")
    public void testIfManagerCanAccessSites() throws Exception {

        // Task as example for normal site
        mvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("task-list"));

        // Cant Access API due to missing token
        mvc.perform(get("/api/jobs"))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string(""));

    }

    @Test
    @WithMockUser(username = "admin", authorities = "service")
    public void testIfServiceCantAccessSites() throws Exception {

        // Cant access normal sites
        mvc.perform(get("/tasks"))
                .andExpect(status().is4xxClientError());

        // Cant Access API due to missing token
        mvc.perform(get("/api/jobs"))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string(""));

        // Can access Landing page
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"));

    }

    @Test
    @WithAnonymousUser
    public void testIfAnonCantAccessSites() throws Exception {
        // Cant access normal sites
        mvc.perform(get("/tasks"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));

        // Cant Access API due to missing token
        mvc.perform(get("/api/jobs"))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string(""));

        // Cant access Landing page
        mvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/login"));

    }
}
