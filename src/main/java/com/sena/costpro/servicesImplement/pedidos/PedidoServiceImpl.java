package com.sena.costpro.servicesImplement.pedidos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.security.access.AccessDeniedException;
import com.sena.costpro.repositoryes.UsuarioAuthRepository;
import com.sena.costpro.dtos.pedidos.DetallePedidoDto;
import com.sena.costpro.dtos.pedidos.PedidoDto;
import com.sena.costpro.mappers.pedido.PedidoMapper;
import com.sena.costpro.models.pedidos.DetallePedido;
import com.sena.costpro.models.pedidos.EstadoPedido;
import com.sena.costpro.models.pedidos.Pedido;
import com.sena.costpro.models.productos.Producto;
import com.sena.costpro.models.usuarios.Cliente;
import com.sena.costpro.models.usuarios.Trabajador;
import com.sena.costpro.repositoryes.ClienteRepository;
import com.sena.costpro.repositoryes.TrabajadorRepository;
import com.sena.costpro.repositoryes.pedidos.PedidoRepository;
import com.sena.costpro.repositoryes.productos.ProductoRepository;
import com.sena.costpro.services.pedidos.PedidoService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final TrabajadorRepository trabajadorRepository;
    private final ProductoRepository productoRepository;
    private final PedidoMapper pedidoMapper;
    private final UsuarioAuthRepository usuarioAuthRepository;


    @Override
    @Transactional
    public PedidoDto guardar(PedidoDto pedidoDto) {
        validarPedidoNuevo(pedidoDto);

        Pedido pedido = pedidoMapper.convierteaEntidad(pedidoDto);
        pedido.setId(null);
        pedido.setCliente(buscarCliente(pedidoDto.getClienteId()));
        pedido.setTrabajador(null);
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setMotivoRechazo(null);
        pedido.setFechaRespuesta(null);

        if (pedido.getDetalles() == null) {
            pedido.setDetalles(new ArrayList<>());
        }

        for (DetallePedidoDto detalleDto : pedidoDto.getDetalles()) {
            Producto producto = buscarProducto(detalleDto.getProductoId());

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDto.getCantidad());

            pedido.agregarDetalle(detalle);
        }

        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        return pedidoMapper.convierteaDto(pedidoGuardado);
    }

    @Override
    @Transactional
    public List<PedidoDto> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(pedidoMapper::convierteaDto)
                .toList();
    }


// Listar únicamente los pedidos del cliente autenticado
@Override
@Transactional
public List<PedidoDto> listarMisPedidos(String username) {

    Long usuarioId = usuarioAuthRepository
            .findByUserWithRolesAndUsuario(username)
            .orElseThrow(() -> new AccessDeniedException(
                    "Usuario no autorizado"))
            .getId();

    Cliente cliente = clienteRepository.findById(usuarioId)
            .orElseThrow(() -> new AccessDeniedException(
                    "El usuario no corresponde a un cliente"));

    return pedidoRepository
            .findByCliente_IdOrderByFechaPedidoDescIdDesc(cliente.getId())
            .stream()
            .map(pedidoMapper::convierteaDto)
            .toList();
}


    @Override
    @Transactional
    public PedidoDto consultarPorId(Long id) {
        Pedido pedido = buscarPedido(id);
        return pedidoMapper.convierteaDto(pedido);
    }

    @Override
    @Transactional
    public PedidoDto actualizar(Long id, PedidoDto pedidoDto) {
        Pedido pedido = buscarPedido(id);

        if (pedidoDto.getClienteId() != null) {
            pedido.setCliente(buscarCliente(pedidoDto.getClienteId()));
        }

        if (pedidoDto.getTrabajadorId() != null) {
            pedido.setTrabajador(buscarTrabajador(pedidoDto.getTrabajadorId()));
        }

        if (pedidoDto.getFechaPedido() != null) {
            pedido.setFechaPedido(pedidoDto.getFechaPedido());
        }

        if (pedidoDto.getFechaRequerida() != null) {
            pedido.setFechaRequerida(pedidoDto.getFechaRequerida());
        }

        if (pedidoDto.getEstado() != null) {
            pedido.setEstado(pedidoDto.getEstado());
        }

        if (pedidoDto.getObservacion() != null) {
            pedido.setObservacion(pedidoDto.getObservacion());
        }

        if (pedidoDto.getMotivoRechazo() != null) {
            pedido.setMotivoRechazo(pedidoDto.getMotivoRechazo());
        }

        if (pedidoDto.getFechaRespuesta() != null) {
            pedido.setFechaRespuesta(pedidoDto.getFechaRespuesta());
        }

        if (pedidoDto.getDetalles() != null) {
            reemplazarDetalles(pedido, pedidoDto.getDetalles());
        }

        Pedido pedidoActualizado = pedidoRepository.save(pedido);
        return pedidoMapper.convierteaDto(pedidoActualizado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Pedido pedido = buscarPedido(id);
        pedido.setEstado(EstadoPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }

    private Pedido buscarPedido(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Pedido no encontrado con id: " + id));
    }

    private Cliente buscarCliente(Long clienteId) {
        if (clienteId == null) {
            throw new IllegalArgumentException("El cliente es obligatorio.");
        }

        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente no encontrado con id: " + clienteId));
    }

    private Trabajador buscarTrabajador(Long trabajadorId) {
        return trabajadorRepository.findById(trabajadorId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Trabajador no encontrado con id: " + trabajadorId));
    }

    private Producto buscarProducto(Long productoId) {
        if (productoId == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado con id: " + productoId));

        if (!Boolean.TRUE.equals(producto.getEstado())) {
            throw new IllegalArgumentException(
                    "No se puede agregar un producto inactivo.");
        }

        return producto;
    }

    private void validarPedidoNuevo(PedidoDto pedidoDto) {
        if (pedidoDto.getFechaPedido() == null) {
            throw new IllegalArgumentException("La fecha del pedido es obligatoria.");
        }

        if (pedidoDto.getFechaRequerida() == null) {
            throw new IllegalArgumentException(
                    "La fecha requerida es obligatoria.");
        }

        if (pedidoDto.getDetalles() == null || pedidoDto.getDetalles().isEmpty()) {
            throw new IllegalArgumentException(
                    "El pedido debe tener al menos un detalle.");
        }

        for (DetallePedidoDto detalle : pedidoDto.getDetalles()) {
            if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
                throw new IllegalArgumentException(
                        "La cantidad debe ser mayor que cero.");
            }
        }
    }

    private void reemplazarDetalles(
            Pedido pedido,
            List<DetallePedidoDto> detallesDto) {

        if (detallesDto.isEmpty()) {
            throw new IllegalArgumentException(
                    "El pedido debe tener al menos un detalle.");
        }

        pedido.getDetalles().clear();

        for (DetallePedidoDto detalleDto : detallesDto) {
            if (detalleDto.getCantidad() == null || detalleDto.getCantidad() <= 0) {
                throw new IllegalArgumentException(
                        "La cantidad debe ser mayor que cero.");
            }

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(buscarProducto(detalleDto.getProductoId()));
            detalle.setCantidad(detalleDto.getCantidad());
            pedido.agregarDetalle(detalle);
        }
    }
}