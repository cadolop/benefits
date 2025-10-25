package com.olimpica.benefits.controller;

import com.olimpica.benefits.route.Route;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping(Route.HEALTH)
    public ResponseEntity<Object> health(){
        Map<String, String> up = new HashMap<>();
        up.put("status", "UP");

        return new ResponseEntity<>(up, HttpStatus.OK);
    }

}
