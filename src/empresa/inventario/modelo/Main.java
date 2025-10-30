package empresa.inventario.modelo;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner datos=new Scanner(System.in);
        Producto.mostrarReglasProduccto();
        Producto p=Producto.solicitar(datos);
        System.out.println(p.calcularValorTotal());
        System.out.println(p.calcularValorTotal(0.5));
    }
}
