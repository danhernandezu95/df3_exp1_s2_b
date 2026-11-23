
package cl.duoc.app3.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cl.duoc.app3.dto.ComentarioRequest;
import cl.duoc.app3.dto.ComentarioResponse;
import cl.duoc.app3.model.ComentarioEntity;
import cl.duoc.app3.repository.ComentarioRepository;
import cl.duoc.app3.repository.PublicacionRepository;

@Service
public class ComentarioServiceImpl implements ComentarioService {

    @Autowired
    ComentarioRepository comentarioRepository;

    @Autowired
    PublicacionRepository publicacionRepository;

    @Override
    public List<ComentarioResponse> getAllComentario() {
        return comentarioRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ComentarioResponse getComentarioById(Long id) {
        return comentarioRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));
    }

    @Override
    public ComentarioResponse createComentario(ComentarioRequest nuevo) {
        if (nuevo.getPublicacion_id() == null) {
            throw new IllegalArgumentException("El ID de publicación no puede ser nulo");
        }

        ComentarioEntity comentario = toEntity(nuevo);
        comentario.setId(null);

        return toDTO(comentarioRepository.saveAndFlush(comentario));
    }

    @Override
    public ComentarioResponse updateComentario(ComentarioRequest nuevo) {
        if (nuevo.getId() == null) {
            throw new IllegalArgumentException("El ID del comentario no puede ser nulo");
        }

        if (!comentarioRepository.existsById(nuevo.getId())) {
            throw new RuntimeException("Comentario no encontrado");
        }

        ComentarioEntity comentario = toEntity(nuevo);

        return toDTO(comentarioRepository.saveAndFlush(comentario));
    }

    @Override
    public boolean deleteComentario(Long id) {
        if (comentarioRepository.existsById(id)) {
            comentarioRepository.deleteById(id);
            return true;
        }

        return false;
    }

    @Override
    public List<ComentarioResponse> getAllComentarioByPublicacionID(Long publicacionID) {
        ComentarioEntity c = new ComentarioEntity();
        c.setPublicacionID(publicacionID);

        List<ComentarioResponse> ret = comentarioRepository.findAll(Example.of(c))
                .stream()
                .map(this::toDTO)
                .toList();

        if (!ret.isEmpty()) {
            return ret;
        }

        return new ArrayList<>();
    }

    ComentarioResponse toDTO(ComentarioEntity comentario) {
        return new ComentarioResponse(
                comentario.getId(),
                comentario.getUsername(),
                comentario.getContenido(),
                comentario.getPublicacion().getId()
        );
    }

    ComentarioEntity toEntity(ComentarioRequest comentario) {
        if (comentario.getPublicacion_id() == null) {
            throw new IllegalArgumentException("El ID de publicación no puede ser nulo");
        }

        var publicacion = publicacionRepository.findById(comentario.getPublicacion_id())
                .orElseThrow(() -> new RuntimeException(
                        "No existe la publicación con ID: " + comentario.getPublicacion_id()
                ));

        return new ComentarioEntity(
                comentario.getId(),
                comentario.getUsername(),
                comentario.getContenido(),
                comentario.getPublicacion_id(),
                publicacion
        );
    }
}
