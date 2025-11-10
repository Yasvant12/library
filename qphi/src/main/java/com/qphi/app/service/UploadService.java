package com.qphi.app.service;

import com.qphi.app.model.requestResponse.Response;
import com.qphi.app.repository.FilesRepository;
import jakarta.persistence.EntityManager;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

@Service
public class UploadService {

    private static final Logger log= LogManager.getLogger(UploadService.class);

    @Autowired
    HttpSession httpSession;

    @Autowired
    EntityManager entityManager;

    @Autowired
    FilesRepository filesRepository;

    @Value("${qphi.file.upload.path}")
    String uploadPath;

    public ResponseEntity<Response> upload(MultipartFile file, Long uploadType) {
        if (file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response("Please select a file to upload.", false, null));
        }
        try {
            byte[] bytes = file.getBytes();
            Long fileReferenceNumber = (Long) entityManager.createNativeQuery("SELECT nextval('file_ref_seq')", Long.class).getSingleResult();
            UserDetails user = (UserDetails) httpSession.getAttribute("user");
            String filePathString = uploadPath + "/" + user.getUsername() + "/" + fileReferenceNumber + "/" + file.getOriginalFilename();
            Path filePath = Paths.get(filePathString);
            if (!Files.exists(filePath.getParent())) {
                Files.createDirectories(filePath.getParent());
            }
            Files.write(filePath, bytes);
            com.qphi.app.model.entity.Files files = getFiles(file, user, fileReferenceNumber);
            com.qphi.app.model.entity.Files saved=filesRepository.save(files);
            return ResponseEntity.status(HttpStatus.OK).body(new Response("", true, saved));
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("Could not upload the file: " + file.getOriginalFilename() + "!", false, null));
        }
    }

    private static com.qphi.app.model.entity.Files getFiles(MultipartFile file, UserDetails user, Long fileReferenceNumber) {
        com.qphi.app.model.entity.Files files=new com.qphi.app.model.entity.Files();
        files.setName(file.getOriginalFilename());
        files.setPath("/" + user.getUsername() + "/" + fileReferenceNumber + "/" + file.getOriginalFilename());
        files.setFileReferenceNumber(fileReferenceNumber);
        files.setType(Objects.requireNonNull(file.getOriginalFilename()).substring(file.getOriginalFilename().lastIndexOf(".")));
        files.setSize(String.valueOf(file.getSize()));
        return files;
    }

}
