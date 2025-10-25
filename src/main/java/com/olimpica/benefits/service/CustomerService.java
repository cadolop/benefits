package com.olimpica.benefits.service;

import com.olimpica.benefits.request.BenefitsRequest;
import com.olimpica.benefits.response.Data;
import com.olimpica.benefits.response.Benefit;
import org.apache.logging.log4j.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.List;

@Service
public class CustomerService {
    @Autowired
    LogOutputService logOutputService;

    @Autowired
    BenefitsService benefitsService;

    public Data getData(BenefitsRequest benefitsRequest) {
        logOutputService.saveLogOutput(
                CustomerService.class,
                Level.INFO,
                MessageFormat.format("getData --benefitsRequest [{0}]", benefitsRequest)
        );

        List<Benefit> benefits = benefitsService.getBenefits(benefitsRequest);
        logOutputService.saveLogOutput(
                CustomerService.class,
                Level.INFO,
                MessageFormat.format("getData --finishDataSize [{0}]", benefits.size())
        );

        return new Data(benefits);
    }

}
