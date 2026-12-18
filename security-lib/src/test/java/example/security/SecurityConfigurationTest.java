package example.security;

import example.security.testapp.SecurityTestApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = SecurityTestApplication.class, properties = "security.enabled=true")
@AutoConfigureMockMvc
class SecurityConfigurationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ApplicationContext context;

    @Test
    void moduleIsLoadedByAutoConfiguration() {
        assertEquals(1, context.getBeansOfType(SecurityConfiguration.class).size());
    }

    @Test
    void anonymousCallerIsRejected() throws Exception {
        mockMvc.perform(get("/v1/customer/guest")).andExpect(status().isUnauthorized());
    }

    @Test
    void guestCanUseGuestEndpointOnly() throws Exception {
        mockMvc.perform(get("/v1/customer/guest").header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isOk());
        mockMvc.perform(get("/v1/customer/admin").header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCanUseAdminEndpoint() throws Exception {
        mockMvc.perform(get("/v1/customer/admin").header(HttpHeaders.AUTHORIZATION, basic("admin")))
                .andExpect(status().isOk());
    }

    @Test
    void wrongPasswordIsRejected() throws Exception {
        String header = "Basic " + Base64.getEncoder()
                .encodeToString("admin:wrong".getBytes(StandardCharsets.UTF_8));
        mockMvc.perform(get("/v1/customer/admin").header(HttpHeaders.AUTHORIZATION, header))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void resourcesAreNotProtected() throws Exception {
        mockMvc.perform(get("/resources/ping")).andExpect(status().isOk());
    }

    private static String basic(String user) {
        return "Basic " + Base64.getEncoder()
                .encodeToString((user + ":password").getBytes(StandardCharsets.UTF_8));
    }
}
