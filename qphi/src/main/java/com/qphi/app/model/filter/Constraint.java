package com.qphi.app.model.filter;

import lombok.Data;

@Data
public class Constraint {
    private String value;
    private String field;
    private String matchMode;
}

