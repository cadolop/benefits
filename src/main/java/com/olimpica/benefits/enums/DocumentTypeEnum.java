package com.olimpica.benefits.enums;

import java.util.Arrays;
import java.util.Optional;

public enum DocumentTypeEnum {
    CED("Cédula de ciudadanía", "CC", "CED"),
    CEX("Cédula de extranjería", "CE", "CEX"),
    PAS("Pasaporte", "PAS", "PAS"),
    NIT("Nit", "NIT", "NIT"),
    PEP("Permiso Especial", null, "PEP");

    private final String description;
    private final String sqlServer;
    private final String as400;

    DocumentTypeEnum(String description, String sqlServer, String as400) {
        this.description = description;
        this.sqlServer = sqlServer;
        this.as400 = as400;
    }

    public String getDescription() {
        return description;
    }

    public String getSqlServer() {
        return sqlServer;
    }

    public String getAs400() {
        return as400;
    }

    public static Optional<DocumentTypeEnum> fromSqlServer(String code) {
        return Arrays.stream(values())
                .filter(td -> code != null && code.equalsIgnoreCase(td.sqlServer))
                .findFirst();
    }

    public static Optional<DocumentTypeEnum> fromAs400(String code) {
        return Arrays.stream(values())
                .filter(td -> code != null && code.equalsIgnoreCase(td.as400))
                .findFirst();
    }

}
