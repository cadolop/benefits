package com.olimpica.benefits.service;

import com.olimpica.benefits.request.BenefitsRequest;
import com.olimpica.benefits.response.Benefit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static com.olimpica.benefits.constant.Constant.DOCUMENT_NUMBER;
import static com.olimpica.benefits.constant.Constant.FIELD_START_DATE;
import static com.olimpica.benefits.constant.Constant.FIELD_DESCRIPTION;
import static com.olimpica.benefits.constant.Constant.FIELD_STATUS;
import static com.olimpica.benefits.constant.Constant.FIELD_END_DATE;
import static com.olimpica.benefits.constant.Constant.FIELD_SEGMENT;
import static com.olimpica.benefits.constant.Constant.START_DATE;

@Service
@Transactional
public class BenefitsService {
    @Value("${olimpica.benefits.query}")
    private String QUERY_BENEFITS;

    @Autowired(required = false)
    @Qualifier("as400JdbcTemplate")
    JdbcTemplate jdbcTemplate;

    @Autowired
    ReadFileService readFileService;

    public List<Benefit> getBenefits(@Valid BenefitsRequest benefitsRequest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate today = LocalDate.now();
        LocalDate startOfYear = today.withDayOfYear(1);
        String startDate = startOfYear.format(formatter);

        String SQL_REQUEST = readFileService.readFile(QUERY_BENEFITS);
        ArrayList<Benefit> benefits = new ArrayList<>();
        jdbcTemplate.query(SQL_REQUEST
                        .replace(":" + DOCUMENT_NUMBER, benefitsRequest.getDocument())
                        .replace(":" + START_DATE, startDate),
                resultSet -> {
                    benefits.add(new Benefit(
                            resultSet.getString(FIELD_SEGMENT),
                            resultSet.getString(FIELD_DESCRIPTION),
                            resultSet.getString(FIELD_START_DATE),
                            resultSet.getString(FIELD_END_DATE),
                            resultSet.getString(FIELD_STATUS)));
        });

        return benefits;
    }

}
