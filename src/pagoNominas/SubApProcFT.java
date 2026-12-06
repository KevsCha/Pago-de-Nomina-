package pagoNominas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SubApProcFT {

    // Esta clase se llama desde ApPrinc, recibe 4 argumentos en argc
    public static void main(String[] args) {

        // se comprueba que exista el fichero de manera infinita
            // espera de un segundo entre cada comprobacion
        List<String> datosMemoria = null;
        Path rutaFichero = null;

        String ruta;
        String name_transferencia;
        String num_transferencia;
        String num_hilos;


        //compruebo los datos que le llegaron

        //Leo los datos enviados desde el otro proceso(ApPrinc)
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            ruta = br.readLine();
            name_transferencia = br.readLine();
            num_transferencia = br.readLine();
            num_hilos = br.readLine();
            //rutaFichero = Path.of(ruta, name_transferencia).toAbsolutePath().normalize();

            //Le asigno la ruta desde donde se ejecuta el proceso
            if ("./".equals(ruta))
                rutaFichero = Path.of("src", SubApProcFT.class.getPackageName(), name_transferencia).toAbsolutePath();
            else
                rutaFichero = null;
            //compruebo si existe el archivo que me envian por parametro
            while(true){
                boolean existe_fich_Transferencia = Files.exists(rutaFichero);
                boolean existe_fich_Bloqueo = Files.exists(Path.of(ruta));

                if(existe_fich_Transferencia && !existe_fich_Bloqueo)
                    break;

                //envio una respuesta a ApPrinc
                System.out.println(existe_fich_Transferencia);

                //Espera del hilo para no saturar el canal ni la memoria
                Thread.sleep(1000);
            }
            System.out.println("continua xq existe");


        }catch (IllegalArgumentException e){
          Thread.currentThread();
        }catch (InterruptedException e){

        } catch (IOException e){
            System.err.println(e.getMessage());
        }



    }

}
