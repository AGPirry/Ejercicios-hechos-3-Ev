package Ej1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

    public class main {

        public static void main(String[] args) {
            try{
            String[] array1 = {"Aranjuez", "Valdemoro", "Chinchón", "Villaconejos", "Noblejas"};
            String[] array2 = {"28300", "28480", "28370", "28360", "28450"};


            FileWriter fw = new FileWriter("C:\\BASURA\\codigosPostales.txt");
            BufferedWriter bw = new BufferedWriter(fw);

                int contador = 1;

                // Recorremos cada elemento del array
                for (int i = 0; i < array1.length; i++) {

                    // Repetimos 5 veces cada ciudad
                    for (int j = 0; j < 5; j++) {
                        bw.write(array1[i] + " | " + array2[i] + " | " + contador);
                        bw.newLine();
                        contador++;


                    }


                }

                System.out.println("Archivo generado correctamente en la carpeta BASURA.");
                bw.close();

            } catch (IOException e) {
                e.getMessage();
            }
        }
    }


