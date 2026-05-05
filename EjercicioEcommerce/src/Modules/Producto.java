package Modules;

public class Producto {
	private int idProducto;
	private String nombre;
	private String marca;
	private double precio;
	private int stock;
	
	public Producto(int idProducto, String nombre, String marca, double precio, int stock) {
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.marca = marca;
		this.precio = precio;
		this.stock = stock;
	}
	
	public void descontarStock(int cantidad) {
		if(stock >= cantidad) {
			stock = stock - cantidad;
		}
	}
	
	public boolean hayStock() {
		boolean respuesta = false;
		if(stock > 0) {
			respuesta = true;
		}
		return respuesta;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "ID: " + idProducto + " | " + nombre + " | " + marca + " | $" + precio + " | Stock: " + stock; 
	}
}
