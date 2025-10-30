package ec.gob.beca.modelo;

import java.util.Scanner;

public class SolicitanteBeca {
    private String nombreCompleto, cedula;
    private double promedio, ingresosFamiliares;
    private boolean tieneRecomendacion;

    public SolicitanteBeca(String nombreCompleto,String cedula,double promedio, double ingresosFamiliares,boolean tieneRecomendacion){
        setCedula(cedula);
        setIngresosFamiliares(ingresosFamiliares);
        setPromedio(promedio);
        setNombreCompleto(nombreCompleto);
        setTieneRecomendacion(tieneRecomendacion);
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

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (0<=promedio && promedio<=10){
            this.promedio = promedio;
        }else{
            System.out.println("Promedio invalido");
        }
    }

    public double getIngresosFamiliares() {
        return ingresosFamiliares;
    }

    public void setIngresosFamiliares(double ingresosFamiliares) {
        if (ingresosFamiliares>=0){
            this.ingresosFamiliares = ingresosFamiliares;
        }else{
            System.out.println("Cantidad invalida");
        }
    }

    public boolean isTieneRecomendacion() {
        return tieneRecomendacion;
    }

    public void setTieneRecomendacion(boolean tieneRecomendacion) {
        this.tieneRecomendacion = tieneRecomendacion;
    }

    public boolean becaAprobada(){
        if (promedio>9 && tieneRecomendacion && ingresosFamiliares<=850){
            return  true;
        } else if (!tieneRecomendacion&&promedio>9&&ingresosFamiliares<800) {
            return  true;
        }else{
            return false;
        }
    }

    public void generarResultado(){
        if (becaAprobada()){
            System.out.println("Solicitud de beca aprobada");
        }else{
            System.out.println("Solicitud de beca rechazada.\n por (el/los) siguinete(s) motivo(s):\n");
            if (promedio<=9 && ingresosFamiliares>850){
                System.out.println("Promedio es menor a 9: "+promedio);
                System.out.println("Ingresos familiares mayores a $850.00: "+ingresosFamiliares);
            }else if(promedio<=9 && !tieneRecomendacion && ingresosFamiliares>800){
                System.out.println("Promedio es menor a 9: "+promedio);
                System.out.println("Sin recomendacion");
                System.out.println("Ingresos familiares mayores a $850.00: "+ingresosFamiliares);
            }else if(promedio>9){
                System.out.println("Promedio es menor a 9: "+promedio);
            } else if (ingresosFamiliares>850) {
                System.out.println("Tus ingresos familiares superan los $850: "+ingresosFamiliares);
            }
        }
    }

    @Override
    public String toString() {
        return "SolicitanteBeca" +"\n"+
                "nombreCompleto=" + nombreCompleto + '\n' +
                "cedula=" + cedula + '\n' +
                "promedio=" + promedio +"\n"+
                "ingresosFamiliares=" + ingresosFamiliares +"\n"+
                "tieneRecomendacion=" + tieneRecomendacion;

    }

    public void calcularHorasEstudio(){
        System.out.println("Las horas de estudio recomendadas son: 20:00 horas semanales");
    }
    public void calcularHorasEstudio(int minutos) {
        int totalHoras = 20 + (minutos / 60);
        int min = minutos % 60;
        System.out.println("Las horas totales de estudio recomendadas son: "+totalHoras+":"+min);
    }

    public static SolicitanteBeca solicitar(Scanner datos){
        System.out.print("Ingrese el nombre completo: ");
        String nombre=datos.nextLine();
        System.out.print("Ingrese su cedula: ");
        String cedula=datos.nextLine();
        System.out.print("Ingrese su promedio: ");
        double promedio=datos.nextDouble();
        System.out.print("Ingrese la cantidad de ingresos familiares: $");
        double ingresos=datos.nextDouble();
        datos.nextLine();
        System.out.print("Tiene recomendacion(true/false): ");
        boolean recomendacion=datos.nextBoolean();
        return new SolicitanteBeca(nombre,cedula,promedio,ingresos,recomendacion);
    }

    public static void mostrarReglasBeca(){
        System.out.println("Para adquirir la beca, es necesario que el estudiante cumpla los siguinetes requisitos:\n1.Promedio mayor a 9.00\n2.Si tiene recomendacion sus ingresos familiares menores a $850\n3.Si no tiene recomendacion, ingresos familiares menores a $800\nEn ninguno de los casos los ingresos familiares deben superar los $850 caso contrario no tendra acceso a la beca.\nAdicional si el estudiante baja el rendimiento se quitara la beca.");
    }
}
