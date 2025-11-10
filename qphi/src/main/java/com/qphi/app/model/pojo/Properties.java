package com.qphi.app.model.pojo;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class Properties implements Serializable {
    private String registryId;
    private String scriptLanguage;
    private String softwareLicense;
    private String softwareWebsite;
}
