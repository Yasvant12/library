package com.qphi.app.model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "form_type")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormType extends Auditable<String> {

    @Id
    private Long id;

    @Column(length = 20, nullable = false)
    private String name;
}

