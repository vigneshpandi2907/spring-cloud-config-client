package com.example.spring_cloud_config_client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
@RefreshScope
public class Controller {

    @Autowired
    Configuration configuration;
    @GetMapping("properties")
    public String getProperties(){
        return "Config Name: "+ configuration.getName()+ " ----$$$$---- Config Description: "+ configuration.getDescription();
    }
}
