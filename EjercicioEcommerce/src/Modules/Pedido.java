package Modules;

public class Pedido {
	private int idPedido;
	private Cliente cliente;
	private Producto producto;
	private int cantidad;
	
	public Pedido(int idPedido, int cantidad, Cliente cliente, Producto producto) {
		this.idPedido = idPedido;
		this.cantidad = cantidad;
		this.producto = producto;
		this.cliente = cliente;
	}
	
	public double calcularTotal() {
		return cantidad * producto.getPrecio();
	}

	public int getIdPedido() {
		return idPedido;
	}

	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public String toString() {
		return "Pedido " + idPedido + " | Cliente: " + cliente + " | Producto: " + producto + " | Cantidad: " + cantidad + " | Total: $" + calcularTotal();
	}
}