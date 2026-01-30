import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class pruebasDeLineal {
      public static void genradorValores2() {

        Random rnd = new Random();
        int nvalores=rnd.nextInt(1,100000);
        System.out.println(nvalores);

          try {
                FileWriter fw = new FileWriter("salida.txt");
                 fw.write(nvalores+"\n");
                for(int i=0;i<nvalores;i++){
                    for(int l=0;l<10;l++){


                        fw.write(String.valueOf(rnd.nextInt(1,100000000))+' ');
                    }
                }
                // Cerrar
                fw.close();

        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
        } 
      }
      public static void main(String[] args) {
        genradorValores2();
        SolucionLineal s1=new SolucionLineal("salida.txt");
        long inicio = System.nanoTime();
        System.out.println(s1.checarArr());
        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0; 
        System.out.println("Filas: " + s1.getNvalores() + "  Tiempo: " + tiempoMs + " ms");
      }
}
