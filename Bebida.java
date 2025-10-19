package preEntregable;

public class Bebida extends Producto {
	private double volumenLitros;

	public Bebida(int id, String nombre, double precio, int stock, double volumenLitros) {
		super(id, nombre, precio, stock);
		this.volumenLitros = volumenLitros;
	}

	@Override
	public void mostrarInformacion() {
		System.out.println("🥤 Bebida: " + getNombre() + " | Precio: $" + getPrecio() + " | Stock: " + getStock()
				+ " | Volumen: " + volumenLitros + "L");
	}
}
