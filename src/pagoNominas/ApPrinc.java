package pagoNominas;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ApPrinc {

    //programa principal,  debera pedir datos al usuario, lanzar SubApProcFT y SubApGenFT
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Mensaje-instrucciones para el usuario
        System.out.println("Introduce los siguientes datos: \n");
        System.out.println(" ---- Nombre fichero:");

        String name_transferencia = sc.nextLine();
        System.out.println(" ---- Ruta:");
        String ruta = sc.nextLine();
        System.out.println(" ---- Numero de transferencias a generar:");
        int num_transferencias = sc.nextInt();
        System.out.println(" ---- Numero de hilos:");
        int num_hilos = sc.nextInt();

// --> Verificar los datos.
        //verificacion de datos
        if ("".equals(name_transferencia))
            name_transferencia = "transfer_data";
        if ("".equals(ruta))
            ruta = "./";

        String classPath = System.getProperty("java.class.path");

        System.out.println("\n---- Clase Path: " + classPath);

        //Arrancar un proceso "SubApProcFT"
        List<String> comandoProc = List.of("java", "-cp", classPath, SubApProcFT.class.getName());
        List<String> comandoGen = List.of("java", "-cp", classPath, SubApGenFT.class.getName());

        System.out.println(comandoProc.toString());
        System.out.println(comandoGen.toString());

        //instancio los processBuilder pasando los arg
        ProcessBuilder pbProcFT = new ProcessBuilder(comandoProc);
        ProcessBuilder pbGenFT = new ProcessBuilder(comandoGen);

        //Inicio los procesos
        try {
            Process procFT = pbProcFT.start();
            Process genFT = pbGenFT.start();


        }catch (IOException e){

            System.err.println(e.getMessage());
        }
    }
}
