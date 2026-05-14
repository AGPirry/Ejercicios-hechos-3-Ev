package Ej4;

import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args){
        File carpeta = new  File("C:\\BASURA");

        for(int i=1 ;i<=5;i++){
            File carpetaNivel1 = new File(carpeta,"carpeta_" + i);
            carpetaNivel1.mkdir();

            for(int j=1 ;j<=5;j++){
                File carpetaNivel2 = new File(carpetaNivel1,"subcarpeta_" + j);
                carpetaNivel2.mkdir();

                for(int k=1 ;k<=5;k++){
                    File carpetaNivel3 = new File(carpetaNivel2,"fichero_" + k + ".txt");
                    carpetaNivel3.mkdir();
                    try {
                        carpetaNivel3.createNewFile();
                    }catch (IOException e){
                        System.err.println("Error al crear el fichero "+carpetaNivel3.getAbsolutePath());
                    }
                }
            }
        }
    }
    public static void recorrerDirectorio(File dir){
        File[] elementos = dir.listFiles();

        for(File f : elementos){;

            System.out.println("Nombre: " + f.getName() + "Tamaño: " + f.length() + "bytes");
            System.out.println();

            if(elementos[f].isDirectory()){
                recorrerDirectorio(elementos[f]);
            }
        }
    }
}
