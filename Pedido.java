package preEntregable;

import java.util.ArrayList;

// Representar un pedido completo (una compra)
public class Pedido {
	private int id;
	private ArrayList<LineaPedido> lineas;

	public Pedido(int id) {
		this.id = id;
		this.lineas = new ArrayList<>();
	}

	public void agregarLinea(Producto producto, int cantidad) {
		if (cantidad <= producto.getStock()) {
			lineas.add(new LineaPedido(producto, cantidad));
			producto.setStock(producto.getStock() - cantidad); // 🔻 Descontar stock
		} else {
			System.out.println(
					"❌ No hay suficiente stock de " + producto.getNombre() + ". Disponible: " + producto.getStock());
		}
	}

	public double calcularTotal() {
		double total = 0;
		for (LineaPedido linea : lineas) {
			total += linea.calcularSubtotal();
		}
		return total;
	}

	public void mostrarPedido() {
		System.out.println("=== Pedido #" + id + " ===");
		for (LineaPedido l : lineas) {
			System.out.println(l);
		}
		System.out.println("Total: $" + calcularTotal());
	}
}
