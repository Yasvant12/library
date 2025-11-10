package com.qphi.app.controller;


import com.qphi.app.constant.Constants;
import com.qphi.app.model.entity.FormRequest;
import com.qphi.app.model.filter.PageFilter;
import com.qphi.app.model.requestResponse.Response;
import com.qphi.app.service.FormRequestService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController()
@RequestMapping("/formrequest")
public class FromRequestController {

    private static final Logger log = LogManager.getLogger(FromRequestController.class);

    @Autowired
    private FormRequestService formRequestService;

    @PostMapping()
    public ResponseEntity<Response> formRequest(@RequestBody FormRequest formRequest) {
        return formRequestService.formRequest(formRequest, Constants.STATUS_WAITING);
    }

    @PostMapping("/save")
    public ResponseEntity<Response> formRequestSave(@RequestBody FormRequest formRequest) {
        return formRequestService.formRequest(formRequest, Constants.STATUS_PENDING);
    }

    @PostMapping("/submitted")
    public ResponseEntity<Response> submitted(@RequestBody PageFilter pageFilter) {
        return formRequestService.submitted(pageFilter);
    }

    @PostMapping("/approval")
    public ResponseEntity<Response> approval(@RequestBody PageFilter pageFilter) {
        return formRequestService.approval(pageFilter);
    }

    @GetMapping("/approve")
    public ResponseEntity<Response> approve(@RequestParam("id") Long formRequestId) {
        return formRequestService.approve(formRequestId);
    }

    @GetMapping("/reject")
    public ResponseEntity<Response> reject(@RequestParam("id") Long formRequestId, @RequestParam("reason") String reason) {
        return formRequestService.reject(formRequestId, reason);
    }

}
