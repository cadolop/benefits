package com.olimpica.benefits.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import static com.olimpica.benefits.constant.Constant.FIELD_START_DATE;
import static com.olimpica.benefits.constant.Constant.FIELD_DESCRIPTION;
import static com.olimpica.benefits.constant.Constant.FIELD_STATUS;
import static com.olimpica.benefits.constant.Constant.FIELD_END_DATE;
import static com.olimpica.benefits.constant.Constant.FIELD_SEGMENT;

public class Benefit {
    @JsonProperty(FIELD_SEGMENT) String segment;
    @JsonProperty(FIELD_DESCRIPTION) String description;
    @JsonProperty(FIELD_START_DATE) String startDate;
    @JsonProperty(FIELD_END_DATE) String endDate;
    @JsonProperty(FIELD_STATUS) String status;

    public Benefit(String segment, String description, String startDate, String endDate, String status) {
        this.segment = segment;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

}
