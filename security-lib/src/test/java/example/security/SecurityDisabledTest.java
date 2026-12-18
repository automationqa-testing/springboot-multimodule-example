package example.security;

import example.security.testapp.SecurityTestApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = SecurityTestApplication.class, properties = "security.enabled=false")
class SecurityDisabledTest {

    @Autowired
    private ApplicationContext context;

    @Test
    void moduleIsNotLoadedWhenDisabled() {
        assertTrue(context.getBeansOfType(SecurityConfiguration.class).isEmpty());
    }
}
