import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String linea="";
        boolean accion;
        System.out.println("Quieres sobreescribir un archivo existente o añadir texto a este ultimo 1-sobrescribir 2-añadir texto");
        String eleccion=scanner.nextLine();
        while (!eleccion.equals("2") && !eleccion.equals("1")){
            System.out.println("Dato no valido, 1-sobrescribir 2-añadir texto");
            eleccion=scanner.nextLine();
        }
        int opcion=Integer.parseInt(eleccion);
        if (opcion==1){
            accion=false;
        }
        else {
            accion=true;
        }
        try (FileWriter fw=new FileWriter("notas.txt",accion);
             BufferedWriter bw=new BufferedWriter(fw)){
            System.out.println("Escribe el texto que quieras guardar");
            while (!linea.equals("FIN1")){
                linea=scanner.nextLine();
                if (!linea.equals("FIN1")){
                    bw.write(linea);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        scanner.close();
    }
}
