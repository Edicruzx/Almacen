package com.ventas.almacen.service;

import com.ventas.almacen.dto.DetalleVentaRequest;
import com.ventas.almacen.dto.VentaRequest;
import com.ventas.almacen.entity.DetalleVenta;
import com.ventas.almacen.entity.Producto;
import com.ventas.almacen.entity.Venta;
import com.ventas.almacen.repository.ProductoRepository;
import com.ventas.almacen.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;





@Service  //  Aquí va la lógica de negocio de la venta
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    public Venta registrarVenta(VentaRequest request) {

        BigDecimal subtotalVenta = BigDecimal.ZERO;
        List<DetalleVenta> detalles = new ArrayList<>();

        Venta venta = Venta.builder()
                .fecha(LocalDateTime.now())
                .estado("REGISTRADA")
                .build();

        for (DetalleVentaRequest item : request.getDetalles()) {

            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + item.getProductoId()));

            if (producto.getStockActual() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            BigDecimal cantidad = BigDecimal.valueOf(item.getCantidad());

            BigDecimal subtotalDetalle = producto.getPrecioVenta().multiply(cantidad);

            producto.setStockActual(producto.getStockActual() - item.getCantidad());

            productoRepository.save(producto);

            DetalleVenta detalle = DetalleVenta.builder()
                    .venta(venta)
                    .producto(producto)
                    .cantidad(item.getCantidad())
                    .precioUnitario(producto.getPrecioVenta())
                    .subtotal(subtotalDetalle)
                    .build();

            detalles.add(detalle);

            subtotalVenta = subtotalVenta.add(subtotalDetalle);
        }

        BigDecimal igv = subtotalVenta.multiply(new BigDecimal("0.18"));
        BigDecimal totalPagar = subtotalVenta.add(igv);

        venta.setSubtotal(subtotalVenta);
        venta.setIgv(igv);
        venta.setTotalPagar(totalPagar);
        venta.setDetalles(detalles);

        return ventaRepository.save(venta);
    }

    public List<Venta> listarVentas() {  // Lista todas las ventas registradas
        return ventaRepository.findAll();
    }

    public Venta buscarPorId(Long id) {  // Busca una venta por id
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con ID: " + id));
    }
}