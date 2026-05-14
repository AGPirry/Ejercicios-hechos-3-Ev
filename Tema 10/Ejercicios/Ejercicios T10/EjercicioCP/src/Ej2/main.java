package Ej2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        String ruta = "C:\\BASURA\\codigosPostales.txt";
        String[] arrayLinea = new String[3];
        String[] arrayCodigoPostal = new String[25];
        int contador=0;
        double suma=0;
        double media=0;
        try {
            FileReader fr = new FileReader(ruta);
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();
            while (linea != null) {
                //System.out.println(linea);

                arrayLinea = linea.split("\\|");
                linea = br.readLine();
                //System.out.println(arrayLinea[1]);
                arrayCodigoPostal[contador]= arrayLinea[1];
                contador++;
            }System.out.println(Arrays.toString(arrayCodigoPostal));
            br.close();

            for(int i=0;i<arrayCodigoPostal.length;i++){
               suma = suma + Double.parseDouble(arrayCodigoPostal[i]);
            }
                media = suma/arrayCodigoPostal.length;
                System.out.println("La media es: " + media);

        }catch (IOException e){
            System.out.print(e.getMessage());
        }
    }
}

