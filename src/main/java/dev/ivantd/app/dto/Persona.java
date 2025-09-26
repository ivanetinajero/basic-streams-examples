package dev.ivantd.app.dto;

import java.time.LocalDate;

public record Persona(
   String nombre,
   String apellido,
   String email,
   LocalDate fechaNacimiento,
   String estadoCivil,
   String profesion,
   double salario,
   double peso,
   String pais
) {}