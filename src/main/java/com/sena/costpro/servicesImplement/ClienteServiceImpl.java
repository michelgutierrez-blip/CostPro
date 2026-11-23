
package com.sena.costpro.servicesImplement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.ClienteDto;
import com.sena.costpro.mappers.ClienteMapper;
import com.sena.costpro.models.usuarios.TipoDocumento;
import com.sena.costpro.models.usuarios.Cliente;
import com.sena.costpro.repositoryes.TipoDocRepository;
import com.sena.costpro.repositoryes.ClienteRepository;
import com.sena.costpro.services.ClienteService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final TipoDocRepository tipoDocRepo;
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    @Transactional
    public ClienteDto guardar(ClienteDto clienteDto) {

        TipoDocumento tipoDoc = tipoDocRepo.findById(clienteDto.getTipoDoc())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Tipo de documento no encontrado con id: " + clienteDto.getTipoDoc()));

        Cliente cliente = clienteMapper.convierteaEntidad(clienteDto);
        cliente.setTipDoc(tipoDoc);

        if (cliente.getFechaRegistro() == null) {
            cliente.setFechaRegistro(LocalDate.now());
        }

        Cliente clienteGuardado = clienteRepository.save(cliente);

        return clienteMapper.convierteaDto(clienteGuardado);
    }

    @Override
    public List<ClienteDto> listarTodos() {

        return clienteRepository.findAll().stream()
                .map(clienteMapper::convierteaDto)
                .toList();
    }

    @Override
    public ClienteDto consultarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        return clienteMapper.convierteaDto(cliente);
    }

    @Override
    public ClienteDto actualizar(Long id, ClienteDto clienteDto) {

        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        clienteEncontrado.setNom(clienteDto.getNomb());
        clienteEncontrado.setApe(clienteDto.getApell());
        clienteEncontrado.setDir(clienteDto.getDirec());
        clienteEncontrado.setTel(clienteDto.getTele());
        clienteEncontrado.setCor(clienteDto.getCorre());

        Cliente clienteActualizado = clienteRepository.save(clienteEncontrado);

        return clienteMapper.convierteaDto(clienteActualizado);
    }

    @Override
    public void eliminar(Long id) {

        Cliente clienteEncontrado = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + id));

        clienteRepository.delete(clienteEncontrado);
    }

}
