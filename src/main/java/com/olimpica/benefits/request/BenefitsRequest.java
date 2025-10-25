package com.olimpica.benefits.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.olimpica.benefits.enums.EnumDocumentTypePattern;

import jakarta.validation.constraints.NotBlank;

import static com.olimpica.benefits.constant.Constant.FIELD_REQ_DOCUMENT_NUMBER;
import static com.olimpica.benefits.constant.Constant.FIELD_REQ_DOCUMENT_TYPE;

public class BenefitsRequest {
        @NotBlank(message = "El tipo de documento no puede ser vacio")
        @EnumDocumentTypePattern(regexp = "CED|CEX|PAS|NIT|PEP")
        @JsonProperty(FIELD_REQ_DOCUMENT_TYPE)
        String documentType;

        @NotBlank(message = "El numero de documento no puede ser vacio")
        @JsonProperty(FIELD_REQ_DOCUMENT_NUMBER)
        String document;

        public String getDocumentType() {
            return documentType;
        }

        public String getDocument() {
            return document;
        }

        @Override
        public String toString() {
                return "BenefitsRequest{" +
                        "documentType='" + documentType + '\'' +
                        ", document='" + document + '\'' +
                        '}';
        }

}
