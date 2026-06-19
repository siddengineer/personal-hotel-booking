package com.potli;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class PotliApplicationTests {

    // Mock the mail sender so Spring context loads without a real SMTP server
    @MockBean
    private JavaMailSender javaMailSender;

    @Test
    void contextLoads() {
        // Verifies the Spring application context starts successfully
    }
}
