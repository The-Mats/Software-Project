package de.navinside.repository;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles({"test","default"})
public class JobControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    private JobRepository jobRepository;

    @Test
    @WithMockUser(username = "admin", authorities = "manager")
    public void showJobs() throws Exception {

        mvc.perform(get("/jobs"))
                .andExpect(status().isOk())
                .andExpect(view().name("list_jobs"));

        verify(jobRepository, times(1)).findAll();
    }

    /*@Test
    @WithMockUser(username = "admin", authorities = "manager")
    public void createJob() throws Exception {
        mvc.perform(get("/jobs/new"))
                .andExpect(view().name("new_job"));

        mvc.perform(post("/job/new")
                        .with(csrf())
                        .param("task", "M")
                        .param("assigned", "M")
                .andExpect(view().name("new_account"))
                .andExpect(model().attributeExists("accounts"))
                ;

        verify(accountRepository, times(0)).save(any());
    }*/



}
