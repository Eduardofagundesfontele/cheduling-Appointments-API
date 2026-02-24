package com.tidev.scheduling_appointments.infrastructure.service;

import com.tidev.scheduling_appointments.infrastructure.entity.Scheduling;
import com.tidev.scheduling_appointments.infrastructure.repository.SchedulingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SchedulingService {

    private final SchedulingRepository repository;

    public Scheduling saveScheduling(Scheduling scheduling){
        LocalDateTime hourScheduling = scheduling.getDateTimeAppointment();
        LocalDateTime hourEnd = scheduling.getDateTimeAppointment().plusHours(1);

        Scheduling scheduled = repository.findByServiceAndDateTimeAppointmentBetween(scheduling.getService(),hourScheduling,hourEnd);

        if (Objects.nonNull(scheduled)){
            throw new RuntimeException("schedule already filled");
        }
        return repository.save(scheduling);

    }
    public void deleteScheduling(LocalDateTime dateTimeAppointment,String customer){

        repository.deleteByDateTimeAppointmentAndCustomer(dateTimeAppointment,customer);
    }
    public Scheduling searchDaySchedule(LocalDate date){
        LocalDateTime firstHourDay = date.atStartOfDay();
        LocalDateTime lastHourDay = date.atTime(23,59,59);

        return repository.findBydateTimeAppointmentBetween(firstHourDay,lastHourDay);

    }

    public Scheduling changeSchedule(Scheduling scheduling,String customer,LocalDateTime dateTimeAppointment){
       Scheduling agenda = repository.findByDateTimeAppointmentAndCustomer( dateTimeAppointment,customer);
        if (Objects.isNull(agenda)){
            throw new RuntimeException("agenda is not filled");
        }
       scheduling.setId(agenda.getId());
        return repository.save(scheduling);
    }



}
