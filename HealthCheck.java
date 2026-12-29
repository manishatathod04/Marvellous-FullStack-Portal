package com.marvellous.MarvellousFullStackProject.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck
{
    @GetMapping("Check")
    public String Check()
    {
        return " Marvellous FullStack is live";
    }
}
