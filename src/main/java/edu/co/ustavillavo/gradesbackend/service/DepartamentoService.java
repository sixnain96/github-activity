package edu.co.ustavillavo.gradesbackend.service;

import edu.co.ustavillavo.gradesbackend.dto.DepartamentoRequest;
import edu.co.ustavillavo.gradesbackend.dto.DepartamentoResponse;
import edu.co.ustavillavo.gradesbackend.model.Departamento;
import edu.co.ustavillavo.gradesbackend.repository.DepartamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public DepartamentoResponse guardar(DepartamentoRequest request) {
        Departamento departamento = new Departamento();
        departamento.setNombre(request.getNombre());
        departamento.setDescripcion(request.getDescripcion());

        Departamento guardado = departamentoRepository.save(departamento);
        return mapToResponse(guardado);
    }

    public List<DepartamentoResponse> listarTodos() {
        return departamentoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public DepartamentoResponse buscarPorId(Long id) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + id));
        return mapToResponse(departamento);
    }

    public DepartamentoResponse actualizar(Long id, DepartamentoRequest request) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + id));

        departamento.setNombre(request.getNombre());
        departamento.setDescripcion(request.getDescripcion());

        Departamento actualizado = departamentoRepository.save(departamento);
        return mapToResponse(actualizado);
    }

    public void eliminar(Long id) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + id));
        departamentoRepository.delete(departamento);
    }

    private DepartamentoResponse mapToResponse(Departamento departamento) {
        return new DepartamentoResponse(
                departamento.getId(),
                departamento.getNombre(),
                departamento.getDescripcion()
        );
    }
}