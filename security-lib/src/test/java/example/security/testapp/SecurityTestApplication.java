package example.security.testapp;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * A small app that loads the security module through its auto-configuration, for tests only.
 */
@SpringBootApplication
public class SecurityTestApplication {

    /**
     * Endpoints with the paths the security module protects.
     */
    @RestController
    static class TestController {

        @GetMapping("/v1/customer/guest")
        String guest() {
            return "guest";
        }

        @GetMapping("/v1/customer/admin")
        String admin() {
            return "admin";
        }

        @GetMapping("/resources/ping")
        String resource() {
            return "pong";
        }
    }
}
