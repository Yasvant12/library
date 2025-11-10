package com.qphi.app.model.requestResponse;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Response {
    private String message;
    private Boolean success;
    private Object data;
}
