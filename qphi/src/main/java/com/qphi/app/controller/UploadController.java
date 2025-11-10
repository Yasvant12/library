package com.qphi.app.controller;


import com.qphi.app.model.requestResponse.Response;
import com.qphi.app.service.UploadService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController()
@RequestMapping("/upload")
public class UploadController {

    private static final Logger log = LogManager.getLogger(UploadController.class);

    @Autowired
    private UploadService uploadService;

    @PostMapping("/file")
    public ResponseEntity<Response> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("uploadType") Long uploadType) {
        return uploadService.upload(file, uploadType);
    }

}
