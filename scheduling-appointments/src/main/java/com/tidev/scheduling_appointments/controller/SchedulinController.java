package com.tidev.scheduling_appointments.controller;

import com.tidev.scheduling_appointments.infrastructure.entity.Scheduling;
import com.tidev.scheduling_appointments.infrastructure.service.SchedulingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/agenda")
@RequiredArgsConstructor
public class SchedulinController {

    private final SchedulingService schedulingService;

    @PostMapping
    public ResponseEntity<Scheduling> saveScheduling(@RequestBody Scheduling scheduling) {
        return ResponseEntity.accepted().body(schedulingService.saveScheduling(scheduling));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteScheduling(@RequestParam String customer, @RequestParam LocalDateTime dateTimeAppointment) {

        schedulingService.deleteScheduling(dateTimeAppointment, customer);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Scheduling> searchDaySchedule(@RequestParam LocalDate date) {
        return ResponseEntity.ok().body(schedulingService.searchDaySchedule(date));
    }

    @PutMapping
    public ResponseEntity<Scheduling> changeSchedule(@RequestBody Scheduling scheduling,
                                                     @RequestParam String customer, @RequestParam LocalDateTime dateTimeAppointment){

        return ResponseEntity.accepted().body(schedulingService.changeSchedule(scheduling,customer,dateTimeAppointment));
    }


}
