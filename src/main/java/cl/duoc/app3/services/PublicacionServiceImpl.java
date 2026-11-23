package cl.duoc.app3.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cl.duoc.app3.dto.PublicacionRequest;
import cl.duoc.app3.dto.PublicacionResponse;
import cl.duoc.app3.model.PublicacionEntity;
import cl.duoc.app3.repository.PublicacionRepository;

@Service 
public class PublicacionServiceImpl implements PublicacionService {
    @Autowired 
    PublicacionRepository publicacionRepository;

    @Override 
    public List<PublicacionResponse> getAllPublicacion() {
        return publicacionRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override 
    public PublicacionResponse getPublicacionById(Long id) {
        if(publicacionRepository.existsById(id)) {
            return publicacionRepository.findById(id).map(this::toDTO).get();
        }
        return new PublicacionResponse();
    }

    @Override 
    public PublicacionResponse createPublicacion (PublicacionRequest nuevo) {
        PublicacionEntity publicacion = toEntity(nuevo);
        publicacion.setId(null);
        return toDTO(publicacionRepository.saveAndFlush(publicacion));
    }

    @Override 
    public PublicacionResponse updatePublicacion(PublicacionRequest nuevo) {
        return toDTO(publicacionRepository.saveAndFlush(toEntity(nuevo)));
    }

    @Override 
    public boolean deletePublicacion(Long id) {
        if (publicacionRepository.existsById(id)) {
            publicacionRepository.deleteById(id);
            return true;
        }
        
        return false;
    }

    @Override
    public List<PublicacionResponse> getAllPublicacionByUsuarioID(Long usuarioID){
        PublicacionEntity p = new PublicacionEntity();
        p.setUsuarioID(usuarioID);
        List<PublicacionEntity> ret = publicacionRepository.findAll(Example.of(p));
        if(ret.size() > 0) {
            return ret.stream()
              .map(this::toDTO)
              .toList();
        }
        return new ArrayList<>();
    }

    @Override 
    public List<PublicacionResponse> getAllPublicacionByCategoria(String categoria) {
        PublicacionEntity p = new PublicacionEntity();
        p.setCategoria(categoria);
        List<PublicacionEntity> ret = publicacionRepository.findAll(Example.of(p));
        if(ret.size() > 0) {
            return  ret.stream()
            .map(this::toDTO)
            .toList();
        }
        return new ArrayList<>();
    }

    PublicacionResponse toDTO(PublicacionEntity publicacion) {
        return new PublicacionResponse (publicacion.getId(), publicacion.getUsuarioID(), publicacion.getContenido(), publicacion.getCategoria());
    }

    PublicacionEntity toEntity(PublicacionRequest publicacion) {
        return new PublicacionEntity(publicacion.getId(), publicacion.getUsuarioID(), publicacion.getContenido(), publicacion.getCategoria());
    }
}