package empresa.recursos.modelo;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner datos=new Scanner(System.in);
        Empleado e=Empleado.solicitar(datos);
        Empleado.mostrarReglasBonificacion();
        System.out.println(e);
        System.out.println("Bonificacion mensual: "+e.calcularBonificacion());
        System.out.println("Bonificacion extra: "+e.calcularBonificacion(10));
    }
}
