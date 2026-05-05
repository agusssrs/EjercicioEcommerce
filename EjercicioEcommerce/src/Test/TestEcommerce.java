package Test;

import Modules.Ecommerce;

public class TestEcommerce {
	public static void main(String[] args) {
		Ecommerce e = new Ecommerce("Mercado Libre");
		
		e.agregarCliente("Agustin", "agustinmancini2@hotmail.com");
		e.agregarCliente("Facundo", "facundoorge@hotmail.com");
		e.agregarCliente("Lucas", "lucasmancini@hotmail.com");
		
		e.agregarProducto("Monitor 24 200hz", "Gigabyte", 230000, 10);
		e.agregarProducto("Teclado 60%", "HyperX", 130000, 5);
		e.agregarProducto("Placa de video Nvidia RTX 5070 12gb", "Nvidia RTX Gigabyte", 1300000, 20);
		
		System.out.println(e);
		
		System.out.println("-------------------------------------------");
		
		e.comprar(0, 0, 2);
		e.comprar(1, 1, 5);
		e.comprar(2, 2, 2);
		
		System.out.println(e);
		System.out.println("-------------------------------------------");
		System.out.println(e.productosEnStock());
		System.out.println("-------------------------------------------");
		System.out.println(e.productosSinStock());
		System.out.println("-------------------------------------------");
		System.out.println("\n\n\n" + e.totalFacuturado());
	}
}
