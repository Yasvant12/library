package com.qphi.app.model.entity;


import com.qphi.app.model.pojo.Properties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "form_request")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormRequest extends Auditable<String>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String userGroup;

    @OneToOne
    @JoinColumn(name = "file", nullable = false)
    private Files file;

    @Column(length = 1000, nullable = false)
    private String description;

    @Column(length = 1000, nullable = false)
    private String justifications;

    @Column(length = 1000)
    private String additionalInformation;

    @Embedded
    @JdbcTypeCode(SqlTypes.JSON)
    private Properties properties;

    @ManyToOne()
    @JoinColumn(name = "status_id", nullable = false)
    private Status status;

    @ManyToOne()
    @JoinColumn(name = "form_type_id", nullable = false)
    private FormType formType;

    @Column(length = 1000)
    private String reason;
}

