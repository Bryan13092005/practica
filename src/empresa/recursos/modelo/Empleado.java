package empresa.recursos.modelo;

import ec.gob.beca.modelo.SolicitanteBeca;

import java.util.Scanner;

public class Empleado {
    private String nombreCompleto,cedula;
	private double salarioMensual;
	private int aniosAntiguedad;
	private boolean esGerente;

    public Empleado(String nombreCompleto,String cedula,double salarioMensual,int aniosAntiguedad,boolean esGerente){
        setCedula(cedula);
        setAniosAntiguedad(aniosAntiguedad);
        setEsGerente(esGerente);
        setNombreCompleto(nombreCompleto);
        setSalarioMensual(salarioMensual);
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (!nombreCompleto.trim().isEmpty()){
            this.nombreCompleto = nombreCompleto.toUpperCase();
        }else{
            System.out.println("Nombre vacio o incorrecto");
        }
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula.length()==10){
            this.cedula = cedula;
        }else{
            System.out.println("La cedula debe tener 10 digitos");
        }
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual>=500){
            this.salarioMensual = salarioMensual;
        }else{
            System.out.println("Salario incorrecto");
        }
    }

    public int getAniosAntiguedad() {
        return aniosAntiguedad;
    }

    public void setAniosAntiguedad(int aniosAntiguedad) {
        if (aniosAntiguedad>=0){
            this.aniosAntiguedad = aniosAntiguedad;
        }else{
            System.out.println("los a;os de antiguedad deben ser al menos 0");
        }
    }

    public boolean isEsGerente() {
        return esGerente;
    }

    public void setEsGerente(boolean esGerente) {
        this.esGerente = esGerente;
    }

    public boolean puedeRecirBonificacion(){
        if (aniosAntiguedad>=5 || salarioMensual<3000){
            return true;
        }
        System.out.println("No cumple las condiciones");
        return false;
    }

    public void generarResultado(){
        if (puedeRecirBonificacion()){
            System.out.println("Has recibido una bonificacion, tu por: ");
            if (aniosAntiguedad>=5 && salarioMensual>3000){
                System.out.println("Tener mas de 5 anios de antiguedad");
            }else if(salarioMensual<3000 && aniosAntiguedad<5){
                System.out.println("Por tener un salario menor a $3000");
            }else{
                System.out.println("Por tener mas de 5 anios de antiguedad y salario menor a $3000");
            }
        }else{
            System.out.println("No puedes recibir binificacion porque tienes un salario mayor a $3000 o no tienes mas de 5 anios de antiguedad");
        }
    }



    @Override
    public String toString() {
        return "Empleado\n" +
                "Nombre completo: " + nombreCompleto + '\n' +
                "Cédula: " + cedula + '\n' +
                "Salario mensual: " + salarioMensual + '\n' +
                "Años de antigüedad: " + aniosAntiguedad + '\n' +
                "Gerente: " + (esGerente ? "Sí" : "No") + '\n' +
                "Bonificación: " + (puedeRecirBonificacion() ? "Sí recibe" : "No recibe");
    }

    public static void mostrarReglasBonificacion(){
        System.out.println("Para obtener una bonificacion necesitas tener mas de 5 anios de experiencia y menos de $3000 en sueldo mensual");
    }

    public double calcularBonificacion(){
        return salarioMensual*1.1;
    }

    public double calcularBonificacion(double extra){
        return (salarioMensual*1.1+extra);
    }

    public static Empleado solicitar(Scanner datos){
        System.out.print("Ingrese el nombre completo: ");
        String nombre=datos.nextLine();
        System.out.print("Ingrese su cedula: ");
        String cedula=datos.nextLine();
        System.out.print("Ingrese su salario mensual: $");
        double salario=datos.nextDouble();
        System.out.print("Ingrese sus anios de antiguedad: ");
        int antiguedad=datos.nextInt();
        datos.nextLine();
        System.out.print("Es gerente (true/false): ");
        boolean gerente=datos.nextBoolean();
        return new Empleado(nombre,cedula,salario,antiguedad,gerente);
    }
}
