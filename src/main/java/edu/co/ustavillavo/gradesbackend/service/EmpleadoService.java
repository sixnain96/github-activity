package edu.co.ustavillavo.gradesbackend.service;

import edu.co.ustavillavo.gradesbackend.dto.EmpleadoRequest;
import edu.co.ustavillavo.gradesbackend.dto.EmpleadoResponse;
import edu.co.ustavillavo.gradesbackend.model.Departamento;
import edu.co.ustavillavo.gradesbackend.model.Empleado;
import edu.co.ustavillavo.gradesbackend.repository.DepartamentoRepository;
import edu.co.ustavillavo.gradesbackend.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;

    public EmpleadoResponse guardar(EmpleadoRequest request) {
        Departamento departamento = departamentoRepository.findById(request.getDepartamentoId())
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + request.getDepartamentoId()));

        Empleado empleado = new Empleado();
        empleado.setNombre(request.getNombre());
        empleado.setApellido(request.getApellido());
        empleado.setCorreo(request.getCorreo());
        empleado.setSalario(request.getSalario());
        empleado.setDepartamento(departamento);

        Empleado guardado = empleadoRepository.save(empleado);
        return mapToResponse(guardado);
    }

    public List<EmpleadoResponse> listarTodos() {
        return empleadoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public EmpleadoResponse buscarPorId(Long id) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
        return mapToResponse(empleado);
    }

    public EmpleadoResponse actualizar(Long id, EmpleadoRequest request) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));

        Departamento departamento = departamentoRepository.findById(request.getDepartamentoId())
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + request.getDepartamentoId()));

        empleado.setNombre(request.getNombre());
        empleado.setApellido(request.getApellido());
        empleado.setCorreo(request.getCorreo());
        empleado.setSalario(request.getSalario());
        empleado.setDepartamento(departamento);

        Empleado actualizado = empleadoRepository.save(empleado);
        return mapToResponse(actualizado);
    }

    public void eliminar(Long id) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
        empleadoRepository.delete(empleado);
    }

    private EmpleadoResponse mapToResponse(Empleado empleado) {
        return new EmpleadoResponse(
                empleado.getId(),
                empleado.getNombre(),
                empleado.getApellido(),
                empleado.getCorreo(),
                empleado.getSalario(),
                empleado.getDepartamento().getId(),
                empleado.getDepartamento().getNombre()
        );
    }
}