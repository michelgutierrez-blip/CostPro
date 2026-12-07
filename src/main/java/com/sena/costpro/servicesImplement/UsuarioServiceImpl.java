package com.sena.costpro.servicesImplement;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.costpro.dtos.UsuarioDto;
import com.sena.costpro.dtos.UsuarioDtoResponse;
import com.sena.costpro.mappers.UsuarioMapper;
import com.sena.costpro.models.auth.UsuarioAuth;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Usuario;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;
import com.sena.costpro.repositoryes.UsuarioRepository;
import com.sena.costpro.services.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final TipoDocRepository tipoDocRepo;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UsuarioDtoResponse guardar(UsuarioDto usuarioDto) {

        // 1. Validar que el tipo de documento exista
        if (usuarioAuthRepository.existsByUser(usuarioDto.getUser())) {
            throw new IllegalArgumentException(
                    "El user de usuario ya se encuentra registrado");
        }
        // 2. Validar que el tipo de documento exista
        TipoDocumento tipoDoc = tipoDocRepo.findById(usuarioDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException("Tipo de documento no encontrado"));

        // 3. Validar que el docuemnto no este registrado
        if (usuarioRepository.existsByTipDocAndNumDoc(
                tipoDoc, usuarioDto.getNumeDoc())) {
            throw new IllegalArgumentException(
                    "El documento ya se encuentra registrado");
        }

        // 4. Convertir DTO a entidad Usuario
        Usuario usuario = usuarioMapper.convierteaEntidad(usuarioDto);

        // los datos que no se optinene desde el mapper, se asignan manualmente, como el
        // id, tipo de documento y ciudad.
        usuario.setId(null);
        usuario.setTipDoc(tipoDoc);

        // 6. Guardar Usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // 7. Crear las credenciales de autenticación
        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuarioGuardado)
                .user(usuarioDto.getUser())
                .pass(passwordEncoder.encode(usuarioDto.getPassword()))
                .build();

        // 8. Guardar credenciales
        usuarioAuthRepository.save(usuarioAuth);

        // 8. Retornar información del usuario
        return usuarioMapper.convierteaDto(usuarioGuardado);

    }

    // Listar todos los Usuarios
    @Override
    // el readOnly = true indica que la transacción es de solo lectura, lo que
    // significa que no se realizarán cambios en la base de datos durante la
    // ejecución del método. Esto puede mejorar el rendimiento y la eficiencia de la
    // consulta.
    @Transactional(readOnly = true)
    public List<UsuarioDtoResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::convierteaDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioDtoResponse consultarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        return usuarioMapper.convierteaDto(usuario);
    }

    @Override
    @Transactional
    public UsuarioDtoResponse actualizar(Long id, UsuarioDto usuarioDto) {
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));

        // Actualizar datos
        usuarioEncontrado.setNom(usuarioDto.getNomb());
        usuarioEncontrado.setApe(usuarioDto.getApell());
        usuarioEncontrado.setDir(usuarioDto.getDirec());
        usuarioEncontrado.setTel(usuarioDto.getTele());

        Usuario usuarioActualizado = usuarioRepository.save(usuarioEncontrado);
        return usuarioMapper.convierteaDto(usuarioActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Usuario usuarioEncontrado = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado con id: " + id));
        usuarioRepository.delete(usuarioEncontrado);
    }

}
