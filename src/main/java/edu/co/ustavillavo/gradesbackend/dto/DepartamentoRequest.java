package edu.co.ustavillavo.gradesbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartamentoRequest {


    private String nombre;
    private String descripcion;
}