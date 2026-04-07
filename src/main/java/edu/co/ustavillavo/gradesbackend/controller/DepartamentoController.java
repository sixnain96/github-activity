package edu.co.ustavillavo.gradesbackend.controller;

import edu.co.ustavillavo.gradesbackend.dto.DepartamentoRequest;
import edu.co.ustavillavo.gradesbackend.dto.DepartamentoResponse;
import edu.co.ustavillavo.gradesbackend.service.DepartamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @PostMapping
    public DepartamentoResponse guardar(@Valid @RequestBody DepartamentoRequest request) {
        return departamentoService.guardar(request);
    }

    @GetMapping
    public List<DepartamentoResponse> listarTodos() {
        return departamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public DepartamentoResponse buscarPorId(@PathVariable Long id) {
        return departamentoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public DepartamentoResponse actualizar(@PathVariable Long id, @Valid @RequestBody DepartamentoRequest request) {
        return departamentoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        departamentoService.eliminar(id);
        return "Departamento eliminado correctamente";
    }
}