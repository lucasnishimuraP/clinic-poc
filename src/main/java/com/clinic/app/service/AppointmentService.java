package com.clinic.app.service;

import com.clinic.app.model.Appointment;
import com.clinic.app.repository.AppointmentRepository;
import com.clinic.app.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final ClientRepository clientRepository;

    public Appointment createAppointment(String cpf, LocalDateTime dateTime) {
        // Verifica se cliente existe
        clientRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        validateAppointmentTime(dateTime);

        // Verifica se já existe agendamento no mesmo horário
        if (appointmentRepository.findByDateTime(dateTime).isPresent()) {
            throw new RuntimeException("Horário já ocupado");
        }

        Appointment appointment = Appointment.builder()
                .clientCpf(cpf)
                .dateTime(dateTime)
                .build();

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByCpf(String cpf) {
        return appointmentRepository.findByClientCpf(cpf);
    }

    public Appointment updateAppointment(Long id, LocalDateTime newDateTime) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));

        validateAppointmentTime(newDateTime);

        // Verifica se o novo horário já está ocupado (por outro agendamento)
        appointmentRepository.findByDateTime(newDateTime).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new RuntimeException("Novo horário já ocupado");
            }
        });

        appointment.setDateTime(newDateTime);
        return appointmentRepository.save(appointment);
    }

    private void validateAppointmentTime(LocalDateTime dateTime) {
        // Segunda a sexta (1 a 5)
        DayOfWeek day = dateTime.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            throw new RuntimeException("O Dr. Manrik trabalha apenas de segunda a sexta");
        }

        // Horário das 8 as 18 (última consulta começa as 17:00 para acabar as 18:00)
        int hour = dateTime.getHour();
        if (hour < 8 || hour >= 18) {
            throw new RuntimeException("O Dr. Manrik atende apenas das 08:00 às 18:00");
        }

        // Regra de 1 hora (deve ser em hora cheia para simplificar a regra de "1h por consulta")
        if (dateTime.getMinute() != 0 || dateTime.getSecond() != 0 || dateTime.getNano() != 0) {
            throw new RuntimeException("As consultas devem ser marcadas em horários cheios (ex: 08:00, 09:00)");
        }
    }
}
