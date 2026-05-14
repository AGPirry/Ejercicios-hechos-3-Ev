package EJ3INPUTOUTPUT;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String ruta = "C:\\BASURA\\nuevo_archivo.bin";
        try {
            FileOutputStream fos = new FileOutputStream(ruta);
            byte[] datos = { 65, 66, 67 };
            fos.write(datos);
            fos.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
        try {
            FileInputStream fis = new FileInputStream(ruta);
            int byteLeido = fis.read();
            while (byteLeido != -1) {
                System.out.print((char)byteLeido);
                byteLeido = fis.read();
            }
            fis.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }

}

