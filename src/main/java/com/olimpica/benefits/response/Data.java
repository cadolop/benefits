package com.olimpica.benefits.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

import static com.olimpica.benefits.constant.Constant.FIELD_CUSTOMER_BENEFITS;

public class Data {
    @JsonProperty(FIELD_CUSTOMER_BENEFITS) List<Benefit> benefits;

    public Data(List<Benefit> benefits) {
        this.benefits = benefits;
    }

}
