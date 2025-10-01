package com.jobportal.job_portal;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "admin123"; // set your desired password
        String hashedPassword = encoder.encode(rawPassword);
        System.out.println(hashedPassword);
    }
}
