package com.sena.costpro.servicesImplement.ventas;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.costpro.dtos.ventas.DetalleVentaDto;
import com.sena.costpro.dtos.ventas.VentaDto;
import com.sena.costpro.models.productos.Producto;
import com.sena.costpro.models.usuarios.Cliente;
import com.sena.costpro.models.usuarios.Trabajador;
import com.sena.costpro.models.ventas.DetalleVenta;
import com.sena.costpro.models.ventas.EstadoVenta;
import com.sena.costpro.models.ventas.Venta;
import com.sena.costpro.repositoryes.ClienteRepository;
import com.sena.costpro.repositoryes.TrabajadorRepository;
import com.sena.costpro.repositoryes.productos.ProductoRepository;
import com.sena.costpro.repositoryes.ventas.VentaRepository;
import com.sena.costpro.services.ventas.VentaService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ClienteRepository clienteRepository;
    private final TrabajadorRepository trabajadorRepository;
    private final ProductoRepository productoRepository;

    @Override
    @Transactional
    public VentaDto guardar(VentaDto ventaDto) {

        Cliente cliente = null;
        if (ventaDto.getClienteId() != null) {
            cliente = clienteRepository.findById(ventaDto.getClienteId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Cliente no encontrado con id: " + ventaDto.getClienteId()));
        }

        Trabajador trabajador = null;
        if (ventaDto.getTrabajadorId() != null) {
            trabajador = trabajadorRepository.findById(ventaDto.getTrabajadorId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Trabajador no encontrado con id: " + ventaDto.getTrabajadorId()));
        }

        Venta venta = Venta.builder()
                .fecha(ventaDto.getFecha() != null ? ventaDto.getFecha() : LocalDate.now())
                .estado(EstadoVenta.COMPLETADA)
                .totalVenta(0.0)
                .cliente(cliente)
                .trabajador(trabajador)
                .build();

        double total = 0.0;

        for (DetalleVentaDto detalleDto : ventaDto.getDetalles()) {

            Producto producto = productoRepository.findById(detalleDto.getProductoId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Producto no encontrado con id: " + detalleDto.getProductoId()));

            if (!Boolean.TRUE.equals(producto.getEstado())) {
                throw new IllegalArgumentException(
                        "El producto está inactivo: " + producto.getNombre());
            }

            if (producto.getStock() < detalleDto.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente de " + producto.getNombre()
                        + ": hay " + producto.getStock()
                        + ", se pidieron " + detalleDto.getCantidad());
            }

            // El precio sale del producto, no de lo que mande el usuario
            double precio = producto.getPrecioVenta();
            double subtotal = precio * detalleDto.getCantidad();

            venta.agregarDetalle(DetalleVenta.builder()
                    .cantidad(detalleDto.getCantidad())
                    .precioUnitario(precio)
                    .subtotal(subtotal)
                    .producto(producto)
                    .build());

            // Se vendió: baja el stock del producto
            producto.setStock(producto.getStock() - detalleDto.getCantidad());
            productoRepository.save(producto);

            total += subtotal;
        }

        venta.setTotalVenta(total);
        return convertirADto(ventaRepository.save(venta));
    }

    @Override
    @Transactional
    public List<VentaDto> listarTodos() {
        return ventaRepository.findAll().stream()
                .map(this::convertirADto)
                .toList();
    }

    @Override
    @Transactional
    public VentaDto consultarPorId(Long id) {
        return convertirADto(buscarVenta(id));
    }

    @Override
    @Transactional
    public VentaDto anular(Long id) {
        Venta venta = buscarVenta(id);

        if (venta.getEstado() == EstadoVenta.ANULADA) {
            throw new IllegalArgumentException("La venta ya está anulada.");
        }

        // Devolver al stock lo que se había descontado
        for (DetalleVenta detalle : venta.getDetalles()) {
            Producto producto = detalle.getProducto();
            producto.setStock(producto.getStock() + detalle.getCantidad());
            productoRepository.save(producto);
        }

        venta.setEstado(EstadoVenta.ANULADA);
        return convertirADto(ventaRepository.save(venta));
    }

    private Venta buscarVenta(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Venta no encontrada con id: " + id));
    }

    // Convierte la venta y sus detalles a un solo DTO de respuesta
    private VentaDto convertirADto(Venta venta) {

        List<DetalleVentaDto> detalles = venta.getDetalles().stream()
                .map(d -> DetalleVentaDto.builder()
                        .idDetalleVenta(d.getIdDetalleVenta())
                        .productoId(d.getProducto().getId())
                        .nombreProducto(d.getProducto().getNombre())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .subtotal(d.getSubtotal())
                        .build())
                .toList();

        return VentaDto.builder()
                .idVenta(venta.getIdVenta())
                .fecha(venta.getFecha())
                .clienteId(venta.getCliente() != null ? venta.getCliente().getId() : null)
                .nombreCliente(venta.getCliente() != null
                        ? venta.getCliente().getNom() + " " + venta.getCliente().getApe()
                        : "Venta ocasional")
                .trabajadorId(venta.getTrabajador() != null ? venta.getTrabajador().getId() : null)
                .totalVenta(venta.getTotalVenta())
                .estado(venta.getEstado())
                .detalles(detalles)
                .build();
    }
}