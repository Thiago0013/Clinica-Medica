package org.example.model;

import java.time.LocalDate;
import java.time.LocalTime;

public record Consulta(int idCliente, int idMedico, LocalDate data, LocalTime hora) {
}