package com.dawidtracz.dogapi.model;

import jakarta.persistence.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "dogs")
@SQLDelete(sql = "UPDATE dogs SET deleted = true WHERE id = ?")
@Where(clause = "deleted = false")
public class Dog {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(length = 36)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String breed;

    private String supplier;

    @Column(name = "badge_id", unique = true)
    private String badgeId;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "date_acquired")
    private LocalDate dateAcquired;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status")
    private DogStatus currentStatus;

    @Column(name = "leaving_date")
    private LocalDate leavingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "leaving_reason")
    private LeavingReason leavingReason;

    @Column(name = "kennelling_characteristic")
    private String kennellingCharacteristic;

    @Column(nullable = false)
    private boolean deleted = false;
}
