package io.hookline.pulse.profile;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ProfileDirectoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProfileDirectoryApplication.class, args);
    }
}
