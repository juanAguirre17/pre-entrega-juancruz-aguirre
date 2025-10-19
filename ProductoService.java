package preEntregable;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// La rensabilidad principal es administrar la coleccion de productos disponibles.
// Se encarga de gestionar el catálogo de productos.
public class ProductoService {
	private List<Producto> productos = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);

	public void crearProductoNuevo(Producto producto) {
		productos.add(producto);
		System.out.println("Producto agregado correctamente al sistema: " + producto.getNombre());
	}

	public void agregarProductoPedido(Pedido pedido) {
		System.out.print("Ingrese ID del producto: ");
		int id = sc.nextInt();
		Producto p = buscarPorId(id);

		if (p != null) {
			System.out.print("Cantidad: ");
			int cantidad = sc.nextInt();
			pedido.agregarLinea(p, cantidad);
		} else {
			System.out.println("Producto no encontrado.");
		}
	}

	public void crearProducto(Scanner sc) { // Agrega productos desde el main.
		System.out.println("\n=== Crear nuevo producto ===");

		System.out.print("Ingrese ID del producto: ");
		int id = sc.nextInt();
		sc.nextLine(); // limpiar buffer

		System.out.print("Ingrese nombre: ");
		String nombre = sc.nextLine();

		System.out.print("Ingrese precio: ");
		double precio = sc.nextDouble();

		System.out.print("Ingrese stock inicial: ");
		int stock = sc.nextInt();
		sc.nextLine();

		Producto nuevo = new Producto(id, nombre, precio, stock);
		productos.add(nuevo);

		System.out.println("✅ Producto agregado correctamente: " + nombre);
	}

	// Buscar productos por nombre (devuelve lista)
	public void buscarPorNombre() {
		System.out.print("Ingrese el nombre del producto a buscar: ");
		String nombre = sc.nextLine().trim();

		List<Producto> encontrados = new ArrayList<>();
		for (Producto p : productos) {
			if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
				encontrados.add(p);
			}
		}

		if (encontrados.isEmpty()) {
			System.out.println("No se encontraron productos con ese nombre.");
		} else {
			mostrarLista(encontrados);
		}
	}

	public void mostrarLista(List<Producto> lista) {
		if (lista.isEmpty()) {
			System.out.println("⚠️ No se encontraron productos.");
		} else {
			System.out.println("=== Productos encontrados ===");
			for (Producto p : lista) {
				p.mostrarInformacion();
			}
		}
	}

	public Producto buscarPorId(int id) {
		for (Producto p : productos) {
			if (p.getId() == id)
				return p;
		}
		return null;
	}

	public void eliminarProducto(Scanner sc) {
		System.out.print("Ingrese el ID del producto a eliminar: ");
		int id = sc.nextInt();
		sc.nextLine(); // limpiar buffer

		Producto encontrado = buscarPorId(id);
		if (encontrado != null) {
			productos.removeIf(p -> p.getId() == id);
			System.out.println("✅ Producto eliminado: " + encontrado.getNombre());
		} else {
			System.out.println("⚠️ No se encontró ningún producto con ese ID.");
		}
	}

	public void mostrarTodos() {
		System.out.println("=======================================");
		System.out.println("                               Lista de productos disponibles!                       ");
		System.out.println("=======================================");
		for (Producto p : productos) {
			p.mostrarInformacion(); // Polimorfismo en acción
		}
	}

	public List<Producto> getProductos() {
		return productos;
	}
}
