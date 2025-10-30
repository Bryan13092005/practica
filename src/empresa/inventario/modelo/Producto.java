package empresa.inventario.modelo;

import ec.gob.beca.modelo.SolicitanteBeca;

import java.util.Scanner;

public class Producto {
    private String nombre,codigo;
    private double precio;
    private int cantidadStock;
    private boolean esPerecible;

    public Producto(String nombre,String codigo,double precio,int cantidadStock,boolean esPerecible){
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setCantidadStock(cantidadStock);
        setEsPerecible(esPerecible);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (!nombre.trim().isEmpty()){
            this.nombre = nombre.toUpperCase();
        }else{
            System.out.println("Nombre vacio o incorrecto");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo.length()>=5) {
            this.codigo = codigo;
        }else {
            System.out.println("Codigo invalido");
        }
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio>=0) {
            this.precio = precio;
        }else{
            System.out.println("Precio incorrecto");
        }
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock>=0) {
            this.cantidadStock = cantidadStock;
        }else{
            System.out.println("Stock incorrecto");
        }
    }

    public boolean isEsPerecible() {
        return esPerecible;
    }

    public void setEsPerecible(boolean esPerecible) {
        this.esPerecible = esPerecible;
    }

    public boolean stokDisponible(){
        if (cantidadStock>0){
            return true;
        }
        return false;
    }

    public static void mostrarReglasProduccto(){
        System.out.println("Cda producto tiene codigo unido de id, precio unitario, nombre y estock, si no hay stock el producto no se puede vender");
    }


    public double calcularValorTotal(){
        return precio*cantidadStock;
    }

    public double calcularValorTotal(double descuento){
        return (calcularValorTotal()-calcularValorTotal()*descuento);
    }

    public static Producto solicitar(Scanner datos){
        System.out.print("Ingrese el nombre del producto: ");
        String nombre=datos.nextLine();
        System.out.print("Ingrese el codigo: ");
        String codigo=datos.nextLine();
        System.out.print("Ingrese su precio: $");
        double precio=datos.nextDouble();
        System.out.print("Ingrese la cantidad de Stock: ");
        int stock=datos.nextInt();
        datos.nextLine();
        System.out.print("Es perecible (true/false): ");
        boolean perecible=datos.nextBoolean();
        return new Producto(nombre,codigo,precio,stock,perecible);
    }

    public String MostrarEstado() {
        return "Producto\n" +
                "nombre=" + nombre + '\n' +
                "codigo=" + codigo + '\n' +
                "precio= $" + precio +"\n"+
                "cantidad Stock= " + cantidadStock +"\n"+
                "Perecible=" + (esPerecible ?"SI":"NO");

    }
}
