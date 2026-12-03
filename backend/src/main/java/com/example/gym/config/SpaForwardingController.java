package com.example.gym.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaForwardingController {

    @GetMapping({"/users", "/plans"})
    public String forwardToFrontend() {
        return "forward:/index.html";
    }
}
