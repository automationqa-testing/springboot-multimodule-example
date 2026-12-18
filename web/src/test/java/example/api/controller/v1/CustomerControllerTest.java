package example.api.controller.v1;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    private static final Pattern ID = Pattern.compile("\"id\":(\\d+)");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void guestEndpointAnswers() throws Exception {
        mockMvc.perform(get("/v1/customer/guest").header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello from customer api - GUEST"));
    }

    @Test
    void adminEndpointNeedsAdmin() throws Exception {
        mockMvc.perform(get("/v1/customer/admin").header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/v1/customer/admin").header(HttpHeaders.AUTHORIZATION, basic("admin")))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello from customer api - ADMIN"));
    }

    @Test
    void createReadListAndDeleteCustomer() throws Exception {
        MvcResult created = mockMvc.perform(post("/v1/customer/admin/customers")
                        .header(HttpHeaders.AUTHORIZATION, basic("admin"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"  Ada  Lovelace \",\"email\":\"Ada.Controller@Example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Ada Lovelace"))
                .andExpect(jsonPath("$.email").value("ada.controller@example.com"))
                .andReturn();

        Matcher matcher = ID.matcher(created.getResponse().getContentAsString());
        assertTrue(matcher.find());
        String id = matcher.group(1);

        mockMvc.perform(get("/v1/customer/guest/customers/" + id).header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ada Lovelace"));

        mockMvc.perform(get("/v1/customer/guest/customers").header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("ada.controller@example.com")));

        mockMvc.perform(delete("/v1/customer/admin/customers/" + id).header(HttpHeaders.AUTHORIZATION, basic("admin")))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/v1/customer/guest/customers/" + id).header(HttpHeaders.AUTHORIZATION, basic("user")))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Customer " + id + " not found"));
    }

    @Test
    void invalidCustomerGivesBadRequest() throws Exception {
        mockMvc.perform(post("/v1/customer/admin/customers")
                        .header(HttpHeaders.AUTHORIZATION, basic("admin"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ada\",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.field").value("email"));
    }

    @Test
    void guestCannotCreateCustomers() throws Exception {
        mockMvc.perform(post("/v1/customer/admin/customers")
                        .header(HttpHeaders.AUTHORIZATION, basic("user"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ada\",\"email\":\"ada.guest@example.com\"}"))
                .andExpect(status().isForbidden());
    }

    private static String basic(String user) {
        return "Basic " + Base64.getEncoder()
                .encodeToString((user + ":password").getBytes(StandardCharsets.UTF_8));
    }
}
