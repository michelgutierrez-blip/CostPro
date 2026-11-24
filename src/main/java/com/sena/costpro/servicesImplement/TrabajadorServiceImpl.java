package com.sena.costpro.servicesImplement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.TrabajadorDto;
import com.sena.costpro.mappers.TrabajadorMapper;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Trabajador;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.TrabajadorRepository;
import com.sena.costpro.services.TrabajadorService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrabajadorServiceImpl implements TrabajadorService {

    private final TipoDocRepository tipoDocRepo;
    private final TrabajadorRepository trabajadorRepository;
    private final TrabajadorMapper trabajadorMapper;

    @Override
    public TrabajadorDto guardar(TrabajadorDto trabajadorDto) {
        TipoDocumento tipoDoc = tipoDocRepo.findById(trabajadorDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tipo de documento no encontrado con id: " + trabajadorDto.getTipoDoc()));

        Trabajador trabajador = trabajadorMapper.convierteaEntidad(trabajadorDto);
        trabajador.setTipDoc(tipoDoc);

        Trabajador trabajadorGuardado = trabajadorRepository.save(trabajador);
        return trabajadorMapper.convierteaDto(trabajadorGuardado);
    }

    @Override
    public List<TrabajadorDto> listarTodos() {
        return trabajadorRepository.findAll().stream()
                .map(trabajadorMapper::convierteaDto)
                .toList();
    }

    @Override
    public TrabajadorDto consultarPorId(Long id) {
        Trabajador trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
        return trabajadorMapper.convierteaDto(trabajador);
    }

    @Override
    public TrabajadorDto actualizar(Long id, TrabajadorDto trabajadorDto) {
        Trabajador trabajadorEncontrado = trabajadorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));

        trabajadorEncontrado.setNom(trabajadorDto.getNomb());
        trabajadorEncontrado.setApe(trabajadorDto.getApell());
        trabajadorEncontrado.setDir(trabajadorDto.getDirec());
        trabajadorEncontrado.setTel(trabajadorDto.getTele());
        trabajadorEncontrado.setCor(trabajadorDto.getCorre());
        trabajadorEncontrado.setFechaIngreso(trabajadorDto.getFechaIngreso());
        trabajadorEncontrado.setHorasTrabajadas(trabajadorDto.getHorasTrabajadas());
        trabajadorEncontrado.setSalario(trabajadorDto.getSalario());
        trabajadorEncontrado.setFechaContratacion(trabajadorDto.getFechaContratacion());

        Trabajador trabajadorActualizado = trabajadorRepository.save(trabajadorEncontrado);
        return trabajadorMapper.convierteaDto(trabajadorActualizado);
    }

    @Override
    public void eliminar(Long id) {
        Trabajador trabajadorEncontrado = trabajadorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado con id: " + id));
        trabajadorRepository.delete(trabajadorEncontrado);
    }

}