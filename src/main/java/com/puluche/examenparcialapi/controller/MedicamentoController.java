package com.puluche.examenparcialapi.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.puluche.examenparcialapi.entity.Medicamento;
import com.puluche.examenparcialapi.repository.MedicamentoRepository;
@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class MedicamentoController {
    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoController(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    @GetMapping("/listar")
    public List<Medicamento> listarMedicamentos() {
        return medicamentoRepository.findAll();
    }
    // GET /api/medicamento/{id} → detalle por id
    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> obtenerMedicamentoPorId(@PathVariable Integer id) {
        Optional<Medicamento> medicamento = medicamentoRepository.findById(id);
        return medicamento.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/medicamento → crear
    @PostMapping
    public Medicamento crearMedicamento(@RequestBody Medicamento medicamento) {
        return medicamentoRepository.save(medicamento);
    }


    // PUT /api/medicamento/{id} → editar completo
    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> actualizarMedicamento(@PathVariable Integer id,
                                                             @RequestBody Medicamento detallesMedicamento) {
        Optional<Medicamento> optionalMedicamento = medicamentoRepository.findById(id);

        if (!optionalMedicamento.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Medicamento medicamento = optionalMedicamento.get();
        medicamento.setNombre(detallesMedicamento.getNombre());
        medicamento.setDosis(detallesMedicamento.getDosis());
        medicamento.setHora(detallesMedicamento.getHora());
        medicamento.setFrecuencia(detallesMedicamento.getFrecuencia());
        medicamento.setNotas(detallesMedicamento.getNotas());
        medicamento.setActivo(detallesMedicamento.getActivo());

        Medicamento actualizado = medicamentoRepository.save(medicamento);
        return ResponseEntity.ok(actualizado);
    }

    // DELETE /api/medicamento/{id} → eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMedicamento(@PathVariable Integer id) {
        if (!medicamentoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        medicamentoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}

