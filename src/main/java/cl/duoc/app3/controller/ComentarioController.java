package cl.duoc.app3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.app3.dto.ComentarioRequest;
import cl.duoc.app3.dto.ComentarioResponse;
import cl.duoc.app3.services.ComentarioService;
import jakarta.validation.Valid;

@RestController  
@RequestMapping("/foro/comentario")
@CrossOrigin(origins = "http://localhost:4200")
public class ComentarioController {

    @Autowired 
    ComentarioService comentarioService;

    public ComentarioController() {}

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("prueba");
    }

    @GetMapping
    public ResponseEntity<List<ComentarioResponse>> getComentarios() {
        return ResponseEntity.ok(comentarioService.getAllComentario());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComentarioResponse> getComentarioById(@PathVariable Long id) {
        return ResponseEntity.ok(comentarioService.getComentarioById(id));
    }

    @GetMapping("/publicacion/{publicacionId}")
    public ResponseEntity<List<ComentarioResponse>> getComentariosByPublicacionId(@PathVariable Long publicacionId) {
        return ResponseEntity.ok(comentarioService.getAllComentarioByPublicacionID(publicacionId));
    }

    @PostMapping
    public ResponseEntity<ComentarioResponse> createComentario(@Valid @RequestBody ComentarioRequest comentario) {
        return ResponseEntity.ok(comentarioService.createComentario(comentario));
    }

    @PutMapping
    public ResponseEntity<ComentarioResponse> updateComentario(@Valid @RequestBody ComentarioRequest comentario) {
        return ResponseEntity.ok(comentarioService.updateComentario(comentario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComentario(@PathVariable Long id) {
        return ResponseEntity.ok(comentarioService.deleteComentario(id));
    }
}
