package com.tidev.scheduling_appointments.infrastructure.repository;

import com.tidev.scheduling_appointments.infrastructure.entity.Scheduling;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

public interface SchedulingRepository extends JpaRepository<Scheduling,Long> {

    Scheduling findByServiceAndDateTimeAppointmentBetween(String service, LocalDateTime dateTimeStart,LocalDateTime dateTimeEnd);

    @Transactional
    void deleteByDateTimeAppointmentAndCustomer(LocalDateTime dateTimeAppointment,String customer);

    Scheduling findBydateTimeAppointmentBetween(LocalDateTime StartDateTime,LocalDateTime EndDateTime);

    Scheduling findByDateTimeAppointmentAndCustomer(LocalDateTime dateTimeAppointment,String customer);
}

