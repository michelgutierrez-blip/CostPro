package com.sena.costpro.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.mappers.UsuarioMapper;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Usuario;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.UsuarioRepository;
import com.sena.costpro.services.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UsuarioServiceImpl implements UsuarioService {

    private final TipoDocRepository tipoDocRepo;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    @Transactional 
    public UsuarioDto guardar(UsuarioDto usuarioDto) {
        // 2. Buscas el TipoDocumento en la BD usando el Byte que viene del DTO
        TipoDocumento tipoDoc = tipoDocRepo.findById(usuarioDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de documento no encontrado con id: " + usuarioDto.getTipoDoc()));

        // 3. Conviertes el DTO a entidad y le asignas el TipoDocumento encontrado
        Usuario usuario = usuarioMapper.convierteaEntidad(usuarioDto);
        usuario.setTipDoc(tipoDoc); // Usa el setter de tu entidad Usuario

        // 4. Guardas y devuelves el resultado convertido a DTO
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return usuarioMapper.convierteaDto(usuarioGuardado);
    }

    @Override 
    public List<UsuarioDto> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(usuarioMapper::convierteaDto)
                .toList();
    }

    @Override
    public UsuarioDto consultarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        return usuarioMapper.convierteaDto(usuario);
    }

    @Override
    public UsuarioDto actualizar(Long id, UsuarioDto usuarioDto) {
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));

        // Actualizar datos 
        usuarioEncontrado.setNom(usuarioDto.getNomb());
        usuarioEncontrado.setApe(usuarioDto.getApell());
        usuarioEncontrado.setDir(usuarioDto.getDirec());
        usuarioEncontrado.setTel(usuarioDto.getTele());
        usuarioEncontrado.setCor(usuarioDto.getCorre());

        Usuario usuarioActualizado = usuarioRepository.save(usuarioEncontrado);
        return usuarioMapper.convierteaDto(usuarioActualizado);
    }

    @Override
    public void eliminar(Long id) {
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        usuarioRepository.delete(usuarioEncontrado);
    }

}
