package preEntregable;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		ProductoService servicio = new ProductoService();
		Pedido pedido = new Pedido(1);
		Scanner sc = new Scanner(System.in);

		// Agregar productos al sistema
		servicio.crearProductoNuevo(new Comida(1, "Hamburguesa", 2500, 10, LocalDate.of(2025, 11, 10)));
		servicio.crearProductoNuevo(new Comida(2, "Pizza", 3200, 8, LocalDate.of(2025, 11, 12)));
		servicio.crearProductoNuevo(new Comida(3, "Empanadas", 1800, 20, LocalDate.of(2025, 11, 8)));
		servicio.crearProductoNuevo(new Comida(4, "Sándwich de milanesa", 2800, 12, LocalDate.of(2025, 11, 15)));
		servicio.crearProductoNuevo(new Comida(5, "Ensalada César", 2300, 7, LocalDate.of(2025, 11, 11)));

		servicio.crearProductoNuevo(new Bebida(6, "Coca-Cola", 1500, 20, 1.5));
		servicio.crearProductoNuevo(new Bebida(7, "Agua mineral", 900, 25, 2.0));
		servicio.crearProductoNuevo(new Bebida(8, "Jugo de naranja", 1200, 15, 1.0));
		servicio.crearProductoNuevo(new Bebida(9, "Cerveza", 1800, 30, 0.5));
		servicio.crearProductoNuevo(new Bebida(10, "Vino tinto", 3500, 6, 0.75));

		servicio.crearProductoNuevo(new Almacen(11, "Papas Fritas", 1000, 15, "McKein"));
		servicio.crearProductoNuevo(new Almacen(12, "Galletitas", 800, 25, "Don Satur"));
		servicio.crearProductoNuevo(new Almacen(13, "Chocolate", 1200, 18, "Cadbury"));
		servicio.crearProductoNuevo(new Almacen(14, "Chicles", 500, 50, "Boobalu"));
		servicio.crearProductoNuevo(new Almacen(15, "Maní salado", 700, 40, "Mani Queen"));

		System.out.println("        ===============================");
		System.out.println("          Te damos la bienvenida a la app de compras 🛒");
		System.out.println("        ===============================");

		menu: while (true) {
			System.out.println("""
								Ingrese el número equivalente a la opción:

								0 - Salir
								1 - Crear nuevo producto
								2 - Ver productos
								3 - Buscar por nombre
								4 - Eliminar producto
					|=====================================|
								5 - Agregar producto al pedido
								6 - Ver pedido
								""");

			int opcionUsuario = sc.nextInt();

			switch (opcionUsuario) {
			case 1 -> servicio.crearProducto(sc);

			case 2 -> servicio.mostrarTodos();

			case 3 -> servicio.buscarPorNombre();

			case 4 -> servicio.eliminarProducto(sc);

			case 5 -> servicio.agregarProductoPedido(pedido);

			case 6 -> pedido.mostrarPedido();

			case 0 -> {
				System.out.println("Gracias por usar la app! 👋");
				break menu;
			}

			default -> System.out.println("Opción incorrecta, intente de nuevo");
			}
		}

		sc.close();
	}
}
