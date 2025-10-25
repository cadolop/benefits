package com.olimpica.benefits.controller;

import com.olimpica.benefits.request.BenefitsRequest;
import com.olimpica.benefits.response.BenefitsResponse;
import com.olimpica.benefits.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import static com.olimpica.benefits.route.Route.BENEFITS;;

@RestController
public class BenefitsController {
    @Autowired
    CustomerService customerService;

    @PostMapping(value = BENEFITS, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<Object> getBenefits(@RequestBody @Valid BenefitsRequest benefitsRequest) {
        return new ResponseEntity<>(new BenefitsResponse(HttpStatus.OK.value(), HttpStatus.OK.name(), customerService.getData(benefitsRequest)), HttpStatus.OK);
    }

}
