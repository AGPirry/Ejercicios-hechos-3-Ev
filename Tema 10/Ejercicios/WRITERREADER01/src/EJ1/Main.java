package EJ1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
        try {
        FileWriter fw = new FileWriter("C:\\BASURA\\HolaMundo.txt",false);
        fw.write("TONTO EL QUE LO LEA" );
        fw.close();
    } catch (IOException e) {
        System.out.print(e.getMessage());

    }
        try {
            String ruta = "C:\\BASURA\\HolaMundo.txt";
            FileReader fr = new FileReader(ruta);

            int caracter =fr.read();

            while (caracter != -1) {
                System.out.print((char) caracter);
                caracter = fr.read();
            }
            fr.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());;
        }


    }
}
