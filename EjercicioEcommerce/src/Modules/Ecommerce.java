package Modules;

import java.util.ArrayList;
import java.util.List;

public class Ecommerce {
	private String nombre;
	private List<Producto> productos;
	private List<Cliente> clientes;
	private List<Pedido> pedidos;
	private int idProducto;
	private int idPedido;
	private int idCliente;
	
	public Ecommerce(String nombre) {
		this.nombre = nombre;
		productos = new ArrayList<Producto>();
		pedidos = new ArrayList<Pedido>();
		clientes = new ArrayList<Cliente>();
		this.idCliente = 0;
		this.idPedido = 0;
		this.idProducto = 0;
	}
	
	public boolean agregarProducto(String nombre, String marca, double precio, int stock) {
		Producto p = new Producto(idProducto, nombre, marca, precio, stock);
		idProducto++;
		return productos.add(p);
	}
	
	public boolean agregarCliente(String nombre, String email) {
		Cliente c = new Cliente(idCliente, nombre, email);
		idCliente++;
		return clientes.add(c);
	}
	
	public Producto traerProducto(int idProducto) {
		Producto aux = null;
		int i = 0;
		
		while(i<productos.size() && aux == null) {
			if(productos.get(i).getIdProducto() == idProducto) {
				aux = productos.get(i);
			}
			i++;
		}
		return aux;
	}
	
	public Cliente traerCliente(int idCliente) {
		Cliente aux = null;
		int i = 0;
		
		while(i<clientes.size() && aux == null) {
			if(clientes.get(i).getIdCliente() == idCliente) {
				aux = clientes.get(i);
			}
			i++;
		}
		
		return aux;
	}
	
	public boolean comprar(int idCliente, int idProducto, int cantidad) {
		Cliente c = traerCliente(idCliente);
		Producto p = traerProducto(idProducto);
		boolean comprado = false;
		if(c != null && p != null && p.getStock() >= cantidad) {
			Pedido nuevo = new Pedido(idPedido, cantidad, c, p);
			p.descontarStock(cantidad);
			idPedido++;
			pedidos.add(nuevo);
			comprado = true;
		}
		return comprado;
	}
	
	public double totalFacuturado() {
		double total = 0;
		for(int i = 0; i < pedidos.size(); i++) {
			total += pedidos.get(i).calcularTotal();
		}
		
		return total;
	}
	
	public List<Producto> productosEnStock(){
		List<Producto> listaAux = new ArrayList<Producto>();
		
		for(int i = 0;i<productos.size(); i++) {
			if(productos.get(i).getStock() > 0) {
				listaAux.add(productos.get(i));
			}
		}
		
		return listaAux;
	}
	
	public List<Producto> productosSinStock(){
		List<Producto> listaAux = new ArrayList<Producto>();
		
		for(int i = 0; i<productos.size(); i++) {
			if(productos.get(i).hayStock() == false) {
				listaAux.add(productos.get(i));
			}
		}
		
		return listaAux;
	}

	@Override
	public String toString() {
		String salida = "";
		
		salida += "Productos:\n";
		for(int i = 0; i<productos.size(); i++) {
			salida += productos.get(i) + "\n";
		}
		
		salida += "\nClientes:\n";
		for(int i = 0; i<clientes.size(); i++) {
			salida += clientes.get(i) + "\n";
		}
		
		salida += "\nPedidos:\n";
		for(int i = 0; i<pedidos.size(); i++) {
			salida += pedidos.get(i) + "\n";
		}
		
		return salida;
	}
}
