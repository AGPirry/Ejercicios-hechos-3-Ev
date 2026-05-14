package EJ2BUFFERED;

import java.io.*;

public class Main {
        public static void main(String[] args){

            String ruta = "C:\\BASURA\\EjemploBUFFERED.txt";

            try {
                FileWriter fw = new FileWriter(ruta,false);
                BufferedWriter bw = new BufferedWriter(fw);
                bw.write("TONTO EL QUE LO LEA" );
                bw.newLine();
                bw.newLine();
                bw.write("TONTO EL QUE LO LEA  X2");
                bw.newLine();
                bw.close();
            } catch (IOException e) {
                System.out.print(e.getMessage());

            }
            try {
                FileReader fr = new FileReader(ruta);
                BufferedReader br = new BufferedReader(fr);
                String linea = br.readLine();
                while (linea != null) {
                    System.out.println(linea);
                    linea = br.readLine();
                }
                br.close();
            } catch (IOException e) {
                System.out.print(e.getMessage());;
            }


        }
}
