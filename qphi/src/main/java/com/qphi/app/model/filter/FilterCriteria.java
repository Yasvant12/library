package com.qphi.app.model.filter;

import lombok.Data;

import java.util.List;

@Data
public class FilterCriteria {
    private String operator;
    private List<Constraint> constraints;
}

