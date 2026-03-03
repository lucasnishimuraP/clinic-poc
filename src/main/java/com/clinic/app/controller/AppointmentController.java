package com.clinic.app.controller;

import com.clinic.app.model.Appointment;
import com.clinic.app.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    //CRIA AGENDAMENTO VINCULADO AO CPF DO CLIENTE JA CRIADO
    @PostMapping("/{cpf}")
    public ResponseEntity<?> createAppointment(
            @PathVariable String cpf,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTime) {
        try {
            return ResponseEntity.ok(appointmentService.createAppointment(cpf, dateTime));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //BUSCA AGENDAMENTOS PELO CPF DO CLIENTE
    @GetMapping("/{cpf}")
    public ResponseEntity<List<Appointment>> getAppointmentsByCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByCpf(cpf));
    }

    //ALTERA AGENDAMENTO PELO ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTime) {
        try {
            return ResponseEntity.ok(appointmentService.updateAppointment(id, dateTime));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
