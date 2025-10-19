package preEntregable;

// Tiene la responsabilidad de representar una línea dentro de un pedido.
// Une producto con una cantidad.
// Es una clase de detalle, usada por Pedido para construir la lista de productos comprados.
public class LineaPedido {
	private Producto producto;
	private int cantidad;

	public LineaPedido(Producto producto, int cantidad) {
		this.producto = producto;
		this.cantidad = cantidad;
	}

	public double calcularSubtotal() { // Calcula el subtotal del precio * la cantidad
		return producto.getPrecio() * cantidad;
	}

	public Producto getProducto() {
		return producto;
	}

	@Override
	public String toString() {
		return producto.getNombre() + " x" + cantidad + " = $" + calcularSubtotal();
	}
}
