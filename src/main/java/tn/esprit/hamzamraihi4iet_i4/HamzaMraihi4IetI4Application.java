package tn.esprit.hamzamraihi4iet_i4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAspectJAutoProxy
@SpringBootApplication
public class HamzaMraihi4IetI4Application {

    public static void main(String[] args) {
        SpringApplication.run(HamzaMraihi4IetI4Application.class, args);
    }

}
