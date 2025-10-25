package com.olimpica.benefits.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import static com.olimpica.benefits.constant.Constant.FIELD_RESPONSE_CODE;
import static com.olimpica.benefits.constant.Constant.FIELD_RESPONSE_DATA;
import static com.olimpica.benefits.constant.Constant.FIELD_RESPONSE_MESSAGE;

public class BenefitsResponse {
    @JsonProperty(FIELD_RESPONSE_CODE) int responseCode;
    @JsonProperty(FIELD_RESPONSE_MESSAGE) String responseMessage;
    @JsonProperty(FIELD_RESPONSE_DATA) Data data;

    public BenefitsResponse(int responseCode, String responseMessage, Data data) {
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.data = data;
    }

}
