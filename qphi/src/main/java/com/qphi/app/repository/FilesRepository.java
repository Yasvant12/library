package com.qphi.app.repository;

import com.qphi.app.model.entity.Files;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilesRepository extends CrudRepository<Files, Long> {
}
