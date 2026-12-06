package pagoNominas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class SubApGenFT {

        //se llama a esta clase y se crea un fichero de bloqueo
    //termina de crear el fichero de transferencia... elimina el fichero de bloqueo

    public static void main(String[] args) {
        String ruta;
        String name_transferencia;
        String num_transferencia;
        Path rutaFichero;

        //Abro el canal para recibir los datos que me envia la ApPrinc
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))){
            ruta = br.readLine();
            name_transferencia = br.readLine();
            num_transferencia = br.readLine();
            if ("./".equals(ruta)){
                rutaFichero = Path.of("src", SubApGenFT.class.getPackageName(), name_transferencia).toAbsolutePath().normalize();
            }
            System.out.println(ruta);
            System.out.println(name_transferencia);
            System.out.println(num_transferencia);

        }catch (IOException e) {
            System.err.println(e.getMessage());
        }


    }

}
