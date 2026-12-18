package example.mail;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * The type Mail service.
 */
@Service
public class MailServiceImpl implements MailService {

    /**
     * The constant logger.
     */
    private static final Logger logger = LoggerFactory.getLogger(MailServiceImpl.class);

    /**
     * The Mail properties.
     */
    private final MailProperties mailProperties;

    /**
     * Creates the service.
     *
     * @param mailProperties the mail settings
     */
    public MailServiceImpl(MailProperties mailProperties) {
        this.mailProperties = mailProperties;
    }

    @Override
    public void sendEmail(String subject, String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("The email text is required");
        }
        logger.info("Start sending the email with subject {} and text {}", resolveSubject(subject), text);
        // business logic here
    }

    /**
     * Picks the subject to send: the given one, or the default subject when it is null or blank.
     *
     * @param subject the requested subject, may be null
     * @return the subject to use
     */
    public String resolveSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            return mailProperties.getDefaultSubject();
        }
        return subject.trim();
    }
}
