package cl.duoc.app3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.app3.dto.PublicacionRequest;
import cl.duoc.app3.dto.PublicacionResponse;
import cl.duoc.app3.services.PublicacionService;
import jakarta.validation.Valid;

@RestController  
@RequestMapping("/foro/publicacion")
@CrossOrigin(origins = "http://localhost:4200")
public class PublicacionController {

    @Autowired 
    PublicacionService publicacionService;

    public PublicacionController() {}

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("prueba");
    }

    @GetMapping
    public ResponseEntity<List<PublicacionResponse>> getPublicacions() {
        return ResponseEntity.ok(publicacionService.getAllPublicacion());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicacionResponse> getPublicacionById(@PathVariable Long id) {
        return ResponseEntity.ok(publicacionService.getPublicacionById(id));
    }

    @GetMapping("/publicacionByUsuarioID/{usuarioID}")
    public ResponseEntity<List<PublicacionResponse>> getPublicacionByUsuarioId(@PathVariable Long usuarioID) {
        return ResponseEntity.ok(publicacionService.getAllPublicacionByUsuarioID(usuarioID));
    }

    @GetMapping("/publicacionByCategoria/{categoria}")
    public ResponseEntity<List<PublicacionResponse>> getPublicacionByCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(publicacionService.getAllPublicacionByCategoria(categoria));
    }

    @PostMapping
    public ResponseEntity<PublicacionResponse> createPublicacion(@Valid @RequestBody PublicacionRequest publicacion) {
        return ResponseEntity.ok(publicacionService.createPublicacion(publicacion));
    }

    @PutMapping
    public ResponseEntity<PublicacionResponse> updatePublicacion(@Valid @RequestBody PublicacionRequest publicacion) {
        return ResponseEntity.ok(publicacionService.updatePublicacion(publicacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePublicacion(@PathVariable Long id) {
        return ResponseEntity.ok(publicacionService.deletePublicacion(id));
    }
}
