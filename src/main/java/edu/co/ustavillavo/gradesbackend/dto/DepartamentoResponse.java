package edu.co.ustavillavo.gradesbackend.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DepartamentoResponse {

    private Long id;
    private String nombre;
    private String descripcion;
}