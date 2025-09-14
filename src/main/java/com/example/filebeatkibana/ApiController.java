package com.example.filebeatkibana;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ApiController {
    private static final Logger log = LoggerFactory.getLogger(ApiController.class);

    @GetMapping("/hello")
    public String hello() {
        Users users = new Users("dongnt1", "nguyen tien dong");
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(users);
            log.info(json); // Ghi nguyên object JSON vào file log
        } catch (Exception e) {
            log.error("Error converting object", e);
        }
        return "Hello Log4j2!";
    }

    @GetMapping("/error")
    public String error() {
        try {
            throw new RuntimeException("Fake error để test log");
        } catch (Exception e) {
            log.error("API /error bị lỗi", e);
            return "Có lỗi xảy ra!";
        }
    }
}
