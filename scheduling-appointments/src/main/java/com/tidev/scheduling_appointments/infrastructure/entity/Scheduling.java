package com.tidev.scheduling_appointments.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Scheduling")
public class Scheduling {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String service;
    private String professional;
    private LocalDateTime dateTimeAppointment;
    private String  customer;
    private String customerPhone;
    private LocalDateTime insertionDate = LocalDateTime.now();

}
