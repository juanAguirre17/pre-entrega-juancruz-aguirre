package preEntregable;

public class Almacen extends Producto {

	private String marca;

	public Almacen(int id, String nombre, double precio, int stock, String marca) {
		super(id, nombre, precio, stock);
		this.marca = marca;

	}

	@Override
	public void mostrarInformacion() {
		System.out.println("🍞 Almacen: " + getNombre() + " | Precio: $" + getPrecio() + " | Stock: " + getStock());
	}

}
