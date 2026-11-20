
package pe.edu.cibertec.puntoutil.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pe.edu.cibertec.puntoutil.dto.VentaRequest;
import pe.edu.cibertec.puntoutil.entity.Venta;
import pe.edu.cibertec.puntoutil.service.VentaService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "*")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @PostMapping
    public ResponseEntity<?> registrarVenta(
            @Valid @RequestBody VentaRequest request) {

        try {
            Venta nuevaVenta = ventaService.registrarVenta(request);

            Map<String, Object> respuesta = Map.of(
                    "id", nuevaVenta.getId(),
                    "total", nuevaVenta.getTotal()
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Venta>> listarVentas() {
        return ResponseEntity.ok(
                ventaService.listarVentas()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(
            @PathVariable Long id) {

        try {
            Venta venta = ventaService.obtenerPorId(id);
            return ResponseEntity.ok(venta);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}
