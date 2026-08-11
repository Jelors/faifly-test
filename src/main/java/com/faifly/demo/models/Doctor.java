package com.faifly.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.TimeZone;

@Entity
@Table(name = "doctors")
@SQLDelete(sql = "UPDATE doctors SET is_deleted = true WHERE id=?")
@SQLRestriction(value = "is_deleted = false")
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private TimeZone timeZone;

    @Column(nullable = false)
    private Boolean isDeleted = false;

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
