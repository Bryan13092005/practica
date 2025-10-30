package ec.gob.beca.modelo;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner datos=new Scanner(System.in);
        SolicitanteBeca.mostrarReglasBeca();
        System.out.print("Desea aplicar para la beca? (S/N): ");
        char respuesta = datos.next().trim().toUpperCase().charAt(0);
        datos.nextLine();
        if (respuesta=='S'){
            SolicitanteBeca sb=SolicitanteBeca.solicitar(datos);
            sb.generarResultado();
            sb.calcularHorasEstudio();
            sb.calcularHorasEstudio(100);
            System.out.println(sb);

        }else{
            System.out.println("gracias");
        }

    }
}