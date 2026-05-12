package com.soyuo.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityExampleApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void homePageIsPublic() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk());
    }

    @Test
    void anonymousUserIsRedirectedToLoginPage() throws Exception {
        mockMvc.perform(get("/user"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    void userRoleCanAccessUserPage() throws Exception {
        mockMvc.perform(get("/user").with(user("user").roles("USER")))
            .andExpect(status().isOk());
    }

    @Test
    void userRoleCannotAccessAdminPage() throws Exception {
        mockMvc.perform(get("/admin").with(user("user").roles("USER")))
            .andExpect(status().isForbidden());
    }

    @Test
    void adminRoleCanAccessAdminPage() throws Exception {
        mockMvc.perform(get("/admin").with(user("admin").roles("ADMIN", "USER")))
            .andExpect(status().isOk());
    }
}
