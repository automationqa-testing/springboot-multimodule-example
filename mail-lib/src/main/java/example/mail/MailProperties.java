package example.mail;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.NotEmpty;

/**
 * The type Mail properties.
 *
 * Alternatives to register this class as bean in the spring app context:
 * a) create a MailConfiguration and use @Bean;
 * b) create a MailConfiguration and use @EnableConfigurationProperties(MailProperties.class);
 */
@Component
@ConfigurationProperties(prefix = "mail")
@Validated
public class MailProperties {

    /**
     * The Default subject.
     */
    @NotEmpty
    private String defaultSubject;

    /**
     * Gets the default subject.
     *
     * @return the default subject
     */
    public String getDefaultSubject() {
        return defaultSubject;
    }

    /**
     * Sets the default subject.
     *
     * @param defaultSubject the default subject
     */
    public void setDefaultSubject(String defaultSubject) {
        this.defaultSubject = defaultSubject;
    }

    @Override
    public String toString() {
        return "MailProperties(defaultSubject=" + defaultSubject + ")";
    }

}
