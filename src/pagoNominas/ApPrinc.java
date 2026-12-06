package pagoNominas;

import java.io.*;
import java.nio.charset.StandardCharsets;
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
        String num_transferencias = sc.nextLine();
        System.out.println(" ---- Numero de hilos:");
        String num_hilos = sc.nextLine();

// --> Verificar los datos.
        if ("".equals(name_transferencia))
            name_transferencia = "transfer_data";
        if ("".equals(ruta))
            ruta = "./";

        String classPath = System.getProperty("java.class.path");
        boolean flagGenFT = false;

        //Arrancar un proceso "SubApProcFT"
        List<String> comandoProc = List.of("java", "-cp", classPath, SubApProcFT.class.getName(), ruta, name_transferencia, num_transferencias, num_hilos);
        List<String> comandoGen = List.of("java", "-cp", classPath, SubApGenFT.class.getName());

        //instancio los processBuilder pasando los arg
        ProcessBuilder pbProcFT = new ProcessBuilder(comandoProc);
        ProcessBuilder pbGenFT = new ProcessBuilder(comandoGen);

        //Inicio los procesos
        try {
            System.out.println(pbProcFT.directory());
            Process procFT = pbProcFT.start();
            try(BufferedWriter bwProcFT = new BufferedWriter(new OutputStreamWriter(procFT.getOutputStream(), StandardCharsets.UTF_8));
                BufferedReader brProcFT = new BufferedReader(new InputStreamReader(procFT.getInputStream()))){
                //enviar los datos por OutputStream
                bwProcFT.write(ruta);
                bwProcFT.newLine();
                bwProcFT.write(name_transferencia);
                bwProcFT.newLine();
                bwProcFT.write(num_transferencias);
                bwProcFT.newLine();
                bwProcFT.write(num_hilos);
                bwProcFT.newLine();
                bwProcFT.flush();
                bwProcFT.close();

                //Espero la respuesta del proceso SubApProcFT para decidir si abro el otro proceso
                String linea;
                while ((linea = brProcFT.readLine()) != null){
                    System.out.println(linea);
                    //Recibe la respuesta del otro proceso decidir si corre a SubApGenFT
                    if ("false".equals(linea) && !flagGenFT){
                        Process genFT = pbGenFT.start();
                        try(BufferedWriter bwGenFT = new BufferedWriter(new OutputStreamWriter(genFT.getOutputStream(), StandardCharsets.UTF_8));
                            BufferedReader brGenFT = new BufferedReader(new InputStreamReader(genFT.getInputStream()))) {

                            bwGenFT.write(ruta);
                            bwGenFT.newLine();
                            bwGenFT.write(name_transferencia);
                            bwGenFT.newLine();
                            bwGenFT.write(num_transferencias);
                            bwGenFT.newLine();
                            bwGenFT.flush();

                            String lineaGen;
                            while ( (lineaGen = brGenFT.readLine()) != null){
                                System.out.println(lineaGen);
                            }

                        }
                        flagGenFT = true;

                        int codigoSalidaGenFT = genFT.waitFor();
                    }
                }
            }

        }catch (InterruptedException e){
            System.err.println(e.getMessage());
        } catch (IOException e){

            System.err.println(e.getMessage());
        }
    }
}
