package com.qphi.app.service;

import com.qphi.app.constant.Constants;
import com.qphi.app.model.entity.FormRequest;
import com.qphi.app.model.entity.Status;
import com.qphi.app.model.filter.Constraint;
import com.qphi.app.model.filter.FilterCriteria;
import com.qphi.app.model.filter.PageFilter;
import com.qphi.app.model.requestResponse.Response;
import com.qphi.app.repository.FormRequestRepository;
import jakarta.persistence.criteria.*;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.*;

@Service
public class FormRequestService {

    private static final Logger log= LogManager.getLogger(FormRequestService.class);

    @Autowired
    FormRequestRepository formRequestRepository;

    @Autowired
    HttpSession httpSession;

    public ResponseEntity<Response> formRequest(FormRequest formRequest, Long statusId) {
        try {
            formRequest.setStatus(new Status(statusId));
            FormRequest formRequestEntity = formRequestRepository.save(formRequest);
            return ResponseEntity.status(HttpStatus.OK).body(new Response("", true, formRequestEntity));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("Could not save the request", false, null));
        }
    }


    public ResponseEntity<Response> submitted(PageFilter filter) {
        UserDetails user = (UserDetails) httpSession.getAttribute("user");
        if (filter.getFilterCriteria()==null){
            filter.setFilterCriteria(new ArrayList<>());
        }
        FilterCriteria criteria= new FilterCriteria();
        criteria.setOperator("and");
        criteria.setConstraints(new ArrayList<>());
        Constraint userConstraint = new Constraint();
        userConstraint.setField("createdBy");
        userConstraint.setValue(user.getUsername());
        userConstraint.setMatchMode("equals");
        criteria.getConstraints().add(userConstraint);
        filter.getFilterCriteria().add(criteria);

        Sort sort = filter.getSortDir().equalsIgnoreCase(Sort.Direction.ASC.name())?
                Sort.by(filter.getSortBy()).ascending(): Sort.by(filter.getSortBy()).descending();
        Pageable pageable = PageRequest.of(filter.getPageNo(), filter.getPageSize(), sort);
        Specification<FormRequest> specification = new Specification<FormRequest>() {
            @Override
            public Predicate toPredicate(@NonNull Root<FormRequest> root, @NonNull CriteriaQuery<?> query, CriteriaBuilder builder) {
                List<Predicate> predicates = new ArrayList<Predicate>();
                if( filter.getFilterCriteria() != null)
                {
                    for (FilterCriteria criteria : filter.getFilterCriteria()) {
                        predicates.add(toPredicates(root, builder, criteria));
                    }
                }
                return builder.and(predicates.toArray(new Predicate[0]));
            }
        };
        return ResponseEntity.status(HttpStatus.OK).body(new Response("", true,formRequestRepository.findAll(specification, pageable)));
    }


    public Predicate toPredicates(Root<FormRequest> root, CriteriaBuilder cb, FilterCriteria criteria) {
        List<Predicate> predicates = new ArrayList<>();
        LocalDate localDate = null;
        Date date = null;
        for (Constraint constraint : criteria.getConstraints()) {
            Path<String> column = null;
            String[] columnPathList = constraint.getField().split("\\.");
            for (int i = 0; i < columnPathList.length; i++) {
                if (i == 0) {
                    column = root.get(columnPathList[i]);
                } else {
                    column = column.get(columnPathList[i]);
                }
            }
            switch (constraint.getMatchMode()) {
                case "contains":
                    predicates.add(cb.like(column, "%" + constraint.getValue() + "%"));
                    break;
                case "notContains":
                    predicates.add(cb.notLike(column, "%" + constraint.getValue() + "%"));
                    break;
                case "startsWith":
                    predicates.add(cb.like(column, constraint.getValue() + "%"));
                    break;
                case "endsWith":
                    predicates.add(cb.like(column, "%"+constraint.getValue() ));
                    break;
                case "equals":
                    predicates.add(cb.equal(column, constraint.getValue()));
                    break;
                case "dateIs":
                    localDate = LocalDate.parse(constraint.getValue());
                    date = Date.from(localDate.atStartOfDay(ZoneOffset.UTC).toInstant());
                    predicates.add(cb.between(root.get(""), date, new Date(date.getTime() + 86399999)));
                    break;
                case "notEquals":
                    predicates.add(cb.notEqual(column, constraint.getValue()));
                    break;
                case "dateIsNot":
                    localDate = LocalDate.parse(constraint.getValue());
                    date = Date.from(localDate.atStartOfDay(ZoneOffset.UTC).toInstant());
                    predicates.add(cb.notEqual(column, date));
                    break;
                case "dateAfter":
                    localDate = LocalDate.parse(constraint.getValue());
                    date = Date.from(localDate.atStartOfDay(ZoneOffset.UTC).toInstant());
                    predicates.add(cb.greaterThan(root.get(constraint.getField()), date));
                    break;
                case "gt":
                    predicates.add(cb.greaterThan(column, constraint.getValue()));
                    break;
                case "dateBefore":
                    localDate = LocalDate.parse(constraint.getValue());
                    date = Date.from(localDate.atStartOfDay(ZoneOffset.UTC).toInstant());
                    predicates.add(cb.lessThan(root.get(constraint.getField()), date));
                    break;
                case "lt":
                    predicates.add(cb.lessThan(column, constraint.getValue()));
                    break;
                case "lte":
                    predicates.add(cb.lessThanOrEqualTo(column, constraint.getValue()));
                    break;
                case "gte":
                    predicates.add(cb.greaterThanOrEqualTo(column, constraint.getValue()));
                    break;
            }
        }
        return criteria.getOperator().equals("and") ? cb.and(predicates.toArray(new Predicate[0])) : cb.or(predicates.toArray(new Predicate[0]));
    }


    public ResponseEntity<Response> approval(PageFilter filter) {
        Sort sort = filter.getSortDir().equalsIgnoreCase(Sort.Direction.ASC.name())?
                Sort.by(filter.getSortBy()).ascending(): Sort.by(filter.getSortBy()).descending();
        Pageable pageable = PageRequest.of(filter.getPageNo(), filter.getPageSize(), sort);
        Specification<FormRequest> specification = new Specification<FormRequest>() {
            @Override
            public Predicate toPredicate(@NonNull Root<FormRequest> root, @NonNull CriteriaQuery<?> query, CriteriaBuilder builder) {
                List<Predicate> predicates = new ArrayList<Predicate>();
                if( filter.getFilterCriteria() != null)
                {
                    for (FilterCriteria criteria : filter.getFilterCriteria()) {
                        predicates.add(toPredicates(root, builder, criteria));
                    }
                }
                return builder.and(predicates.toArray(new Predicate[0]));
            }
        };
        return ResponseEntity.status(HttpStatus.OK).body(new Response("", true,formRequestRepository.findAll(specification, pageable)));
    }

    public ResponseEntity<Response> approve(Long formRequestId) {
        return statusChange(formRequestId, Constants.APPROVED_PENDING, null);
    }

    public ResponseEntity<Response> reject(Long formRequestId, String reason) {
        return statusChange(formRequestId, Constants.REJECTED_PENDING, reason);
    }

    public ResponseEntity<Response> statusChange(Long formRequestId, Long statusId, String reason) {
        try {
            Optional<FormRequest> formRequest = formRequestRepository.findById(formRequestId);
            if(formRequest.isEmpty()){
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("Request not found", true, null));
            }
            formRequest.get().setStatus(new Status(statusId));
            if (reason != null) {
                formRequest.get().setReason(reason);
            }
            FormRequest formRequestEntity = formRequestRepository.save(formRequest.get());
            return ResponseEntity.status(HttpStatus.OK).body(new Response("", true, formRequestEntity));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("Could not approve the request", false, null));
        }
    }
}
