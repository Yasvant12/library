package com.qphi.app.model.filter;

import lombok.Data;

import java.util.List;

@Data
public class PageFilter {
    private List<FilterCriteria> filterCriteria;
    String sortBy;
    String sortDir;
    int pageNo;
    int pageSize;
}

