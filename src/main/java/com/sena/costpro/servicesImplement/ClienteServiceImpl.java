
package com.sena.costpro.servicesImplement;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.ClienteDto;
import com.sena.costpro.exceptions.CustomExceptions.ValidacionMultipleException;
import com.sena.costpro.exceptions.RecursoNoEncontradoException;
import com.sena.costpro.mappers.ClienteMapper;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.auth.Rol;
import com.sena.costpro.models.auth.UsuarioAuth;
import com.sena.costpro.models.auth.UsuarioAuthRol;
import com.sena.costpro.models.usuarios.Cliente;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;
import com.sena.costpro.repositoryes.UsuarioAuthRolRepository;
import com.sena.costpro.repositoryes.UsuarioRepository;
import com.sena.costpro.repositoryes.ClienteRepository;
import com.sena.costpro.repositoryes.RolRepository;
import com.sena.costpro.services.ClienteService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final TipoDocRepository tipoDocRepo;
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioAuthRolRepository usuarioAuthRoleRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public ClienteDto guardar(ClienteDto clienteDto) {

        Map<String, String> errores = new LinkedHashMap<>();

        TipoDocumento tipoDoc = null;
        try {
            tipoDoc = tipoDocRepo.findById(clienteDto.getTipoDoc())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "Tipo de documento no encontrado con id: " + clienteDto.getTipoDoc()));
        } catch (RecursoNoEncontradoException ex) {
            errores.put("tipoDoc", ex.getMessage());
        }

        if (tipoDoc != null) {
            boolean documentoExistente = usuarioRepository.existsByTipDocAndNumDoc(
                    tipoDoc, clienteDto.getNumeDoc());
    
        try {
            if (documentoExistente) {
                throw new IllegalArgumentException(
                        "El documento ya se encuentra registrado");
            }
        } catch (IllegalArgumentException ex) {
            errores.put("numeDoc", ex.getMessage());
        }}

        boolean userExistente = usuarioAuthRepository.existsByUser(clienteDto.getUser());
        try {
            if (userExistente) {
                throw new IllegalArgumentException(
                        "El user de usuario ya se encuentra registrado");
            }
        } catch (IllegalArgumentException ex) {
            errores.put("user", ex.getMessage());
        }

        Cliente cliente = clienteMapper.convierteaEntidad(clienteDto);
        cliente.setId(null);
        cliente.setTipDoc(tipoDoc);

        if (cliente.getFechaRegistro() == null) {
            cliente.setFechaRegistro(LocalDate.now());
        }

        if (!errores.isEmpty()) {
            throw new ValidacionMultipleException(errores);
        }

        Cliente clienteGuardado = clienteRepository.save(cliente);

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(clienteGuardado)
                .user(clienteDto.getUser())
                .pass(passwordEncoder.encode(clienteDto.getPassword()))
                .build();
        usuarioAuthRepository.save(usuarioAuth);

        Rol rolCliente = rolRepository.findByNombre("ROLE_CLIENTE")
                .orElseThrow(() -> new EntityNotFoundException(
                        "Rol 'ROLE_CLIENTE' no encontrado"));

    UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                .usuarioAuth(usuarioAuth)
                .rol(rolCliente)
                .observacion("Asignación automática al crear cliente")
                .build();
        usuarioAuthRoleRepository.save(asignacion);

        return clienteMapper.convierteaDto(clienteGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDto> listarTodos() {

        return clienteRepository.findAll().stream()
                .map(clienteMapper::convierteaDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true) 
    public ClienteDto consultarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        return clienteMapper.convierteaDto(cliente);
    }

    @Override
    @Transactional
    public ClienteDto actualizar(Long id, ClienteDto clienteDto) {

        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        clienteEncontrado.setNom(clienteDto.getNomb());
        clienteEncontrado.setApe(clienteDto.getApell());
        clienteEncontrado.setDir(clienteDto.getDirec());
        clienteEncontrado.setTel(clienteDto.getTele());

        Cliente clienteActualizado = clienteRepository.save(clienteEncontrado);

        return clienteMapper.convierteaDto(clienteActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        clienteRepository.delete(clienteEncontrado);
    }

}
