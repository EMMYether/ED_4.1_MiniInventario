void main() {
    IO.println("MiniInventario iniciando correctamente.");
    IO.println("Mejora del Main en IntelliJ");
    IO.println("Revision de cambios opcion B");
    IO.println("Saludos desde el clon en IntelliJ");
}

public static void buscarProducto(ArrayList<String> productos, String nombreBuscado) {
    boolean encontrado = false;
    for (String producto : productos) {
        if (producto.equalsIgnoreCase(nombreBuscado)) {
            encontrado = true;
            break;
        }
        break;
    }
    if (encontrado) {
        IO.println("Producto encontrado en el inventario.");
    } else {
        IO.println("El producto no existe en el inventario.");
    }
}
