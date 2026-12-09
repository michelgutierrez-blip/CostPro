package com.sena.costpro.servicesImplement;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.costpro.dtos.TrabajadorDto;
import com.sena.costpro.mappers.TrabajadorMapper;
import com.sena.costpro.models.auth.Rol;
import com.sena.costpro.models.auth.UsuarioAuth;
import com.sena.costpro.models.auth.UsuarioAuthRol;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Trabajador;
import com.sena.costpro.repositoryes.RolRepository;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.TrabajadorRepository;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;
import com.sena.costpro.repositoryes.UsuarioAuthRolRepository;
import com.sena.costpro.repositoryes.UsuarioRepository;
import com.sena.costpro.services.TrabajadorService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrabajadorServiceImpl implements TrabajadorService {

        private final UsuarioRepository usuarioRepository;
        private final UsuarioAuthRepository usuarioAuthRepository;
        private final UsuarioAuthRolRepository usuarioAuthRoleRepository;
        private final RolRepository rolRepository;
        private final TipoDocRepository tipoDocRepo;
        private final TrabajadorRepository trabajadorRepository;
        private final TrabajadorMapper trabajadorMapper;
        private final PasswordEncoder passwordEncoder;

        @Override
        @Transactional
        public TrabajadorDto guardar(TrabajadorDto trabajadorDto) {

        // 1. validar que el usuario  no exista 
        if (usuarioAuthRepository.existsByUser(trabajadorDto.getUser())) {
                throw new IllegalArgumentException(
                        "El nombre de usuario ya se encuentra registrado");
        }
        // 2. buscar el tipo de documento
        TipoDocumento tipoDoc = tipoDocRepo.findById(trabajadorDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tipo de documento no encontrado con id: " + trabajadorDto.getTipoDoc()));

        // 3. validar que el docuemento no este registrado
        if (usuarioRepository.existsByTipDocAndNumDoc(
                        tipoDoc, trabajadorDto.getNumeDoc())) {
                throw new IllegalArgumentException(
                        "El documento ya se encuentra registrado");
        }

        // 4. Buscar el rol 
        Rol rol = rolRepository.findById(trabajadorDto.getRolId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Rol no encontrado con id: " + trabajadorDto.getRolId()));

        // 5. Convertir DTO a entidad Trabajador
        Trabajador trabajador = trabajadorMapper.convierteaEntidad(trabajadorDto);
        trabajador.setTipDoc(tipoDoc);

        // 6. Guardar Trabajador
        Trabajador trabajadorGuardado = trabajadorRepository.save(trabajador);

        // 7. Crear cuenta de autentificacion 
        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(trabajadorGuardado)
                .user(trabajadorDto.getUser())
                .pass(passwordEncoder.encode(trabajadorDto.getPassword()))
                .build();

        usuarioAuthRepository.save(auth);

        // 8. Asignar rol al usuario
        UsuarioAuthRol asignacion = UsuarioAuthRol.builder()
                .usuarioAuth(auth)
                .rol(rol)
                .build();
        usuarioAuthRoleRepository.save(asignacion);

        // 9. Retornar los datos del trabjador
        return trabajadorMapper.convierteaDto(trabajadorGuardado);
        }

        @Override
        @Transactional(readOnly = true)
        public List<TrabajadorDto> listarTodos() {
                return trabajadorRepository.findAll().stream()
                        .map(trabajadorMapper::convierteaDto)
                        .toList();
        }

        @Override
        @Transactional(readOnly = true)
        public TrabajadorDto consultarPorId(Long id) {
                Trabajador trabajador = trabajadorRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
        return trabajadorMapper.convierteaDto(trabajador);
        }

        @Override
        @Transactional
        public TrabajadorDto actualizar(Long id, TrabajadorDto trabajadorDto) {
                Trabajador trabajadorEncontrado = trabajadorRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));

        trabajadorEncontrado.setNom(trabajadorDto.getNomb());
        trabajadorEncontrado.setApe(trabajadorDto.getApell());
        trabajadorEncontrado.setDir(trabajadorDto.getDirec());
        trabajadorEncontrado.setTel(trabajadorDto.getTele());
        trabajadorEncontrado.setFechaIngreso(trabajadorDto.getFechaIngreso());
        trabajadorEncontrado.setHorasTrabajadas(trabajadorDto.getHorasTrabajadas());
        trabajadorEncontrado.setSalario(trabajadorDto.getSalario());
        trabajadorEncontrado.setFechaContratacion(trabajadorDto.getFechaContratacion());

        Trabajador trabajadorActualizado = trabajadorRepository.save(trabajadorEncontrado);
        return trabajadorMapper.convierteaDto(trabajadorActualizado);
        }

        @Override
        @Transactional
        public void eliminar(Long id) {
                Trabajador trabajadorEncontrado = trabajadorRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
        trabajadorRepository.delete(trabajadorEncontrado);
        }

}