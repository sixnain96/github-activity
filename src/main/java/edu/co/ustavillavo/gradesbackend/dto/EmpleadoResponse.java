package edu.co.ustavillavo.gradesbackend.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EmpleadoResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private String correo;
    private Double salario;
    private Long departamentoId;
    private String departamentoNombre;
}