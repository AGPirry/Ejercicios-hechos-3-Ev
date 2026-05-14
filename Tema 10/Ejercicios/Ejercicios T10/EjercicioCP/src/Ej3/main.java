package Ej3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import com.fasterxml.jackson.databind.ObjectMapper;

    public class main {
        public static void main(String[] args) {
            ArrayList<poblacion> nombreArray = new ArrayList<>();
            String ruta = "C:\\BASURA\\codigosPostales.txt";
            String ruta2 = "C:\\BASURA\\codigosPostales.json";
            ObjectMapper mapper = new ObjectMapper();
            String[] arrayLinea = new String[3];
            try {
                FileReader fr = new FileReader(ruta);
                BufferedReader br = new BufferedReader(fr);
                String linea = br.readLine();
                while (linea != null) {
                    //System.out.println(linea);
                    arrayLinea = linea.split("\\|");
                    nombreArray.add(new poblacion(arrayLinea[0],arrayLinea[1],arrayLinea[2]));
                    linea = br.readLine();
                    //System.out.println(arrayLinea[1]);
                }
                System.out.println(nombreArray);
                br.close();
                mapper.writeValue(new File(ruta2), nombreArray);

            }catch (IOException e){
                System.out.print(e.getMessage());
            }
        }
}
