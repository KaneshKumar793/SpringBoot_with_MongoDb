package springbootdev.jApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {


    @GetMapping("health_check")
    public String healthcheck(){

        return "OK";
    }
}
