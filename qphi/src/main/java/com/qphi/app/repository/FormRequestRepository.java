package com.qphi.app.repository;

import com.qphi.app.model.entity.FormRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormRequestRepository extends CrudRepository<FormRequest, Long> {
    Page<FormRequest> findAll(Specification<FormRequest> specification, Pageable pageable);
}
