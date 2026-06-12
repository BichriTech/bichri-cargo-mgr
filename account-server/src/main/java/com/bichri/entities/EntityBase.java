package com.bichri.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;


@MappedSuperclass
@Getter
@Setter
public abstract class EntityBase implements Serializable {

    private static final long serialVersionUID = -8650355846833587628L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Date_creation")
    @Temporal(TemporalType.DATE)
    private LocalDate createdAt;

    @Column(name = "Date_modification")
    @Temporal(TemporalType.DATE)
    private LocalDate updatedAt;

    @Column(name = "is_enabled", columnDefinition = "CHAR DEFAULT 1")
    //@Type("org.hibernate.type.NumericBooleanType")
    @Convert(converter = org.hibernate.type.NumericBooleanConverter.class)
    private boolean isEnabled = true;

    @Column(name = "is_deleted", columnDefinition = "CHAR DEFAULT 0")
    //@Type(type ="org.hibernate.type.NumericBooleanType")
    @Convert(converter = org.hibernate.type.NumericBooleanConverter.class)
    private boolean isDeleted = false;

}
