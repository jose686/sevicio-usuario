package com.joserodriguezdeveloper.usuarios.serviciosimpl;


import com.joserodriguezdeveloper.usuarios.dto.rol.RolDTO;
import com.joserodriguezdeveloper.usuarios.modelo.Roles;
import com.joserodriguezdeveloper.usuarios.repositorio.RolesRepository;
import com.joserodriguezdeveloper.usuarios.servicios.IRolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RolesServiceImpl implements IRolesService {

    private final RolesRepository rolesRepository;

    @Autowired
    public RolesServiceImpl(RolesRepository rolesRepository) {
        this.rolesRepository = rolesRepository;
    }

    @Override
    public List<RolDTO> listarTodos() {

        return rolesRepository.findAll().stream()
                .map(rol -> new RolDTO(rol.getIdRol(), rol.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Roles> buscarPorNombre(String nombre) {
        return rolesRepository.findByName(nombre);
    }


    @Override
    public RolDTO guardar(RolDTO rolDTO) {

        Roles entity = new Roles();
        entity.setName("ROLE_" + rolDTO.getName().toUpperCase());
        Roles guardado = rolesRepository.save(entity);
        return convertirADTO(guardado);
    }

    @Override
    public void eliminar(Long id) {
        rolesRepository.deleteById(id);
    }

    // Método de utilidad para mapear
    private RolDTO convertirADTO(Roles entidad) {
        RolDTO dto = new RolDTO();
        dto.setIdRol(entidad.getIdRol());
        dto.setName(entidad.getName());
        return dto;
    }
}
