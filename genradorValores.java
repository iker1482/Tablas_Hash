import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class genradorValores {
    public static void main(String[] args) {
        Random rnd = new Random();
        int nvalores=rnd.nextInt(1,10);
        System.out.println(nvalores);

          try {
                FileWriter fw = new FileWriter("salida.txt");
                 fw.write(nvalores+"\n");
                for(int i=0;i<nvalores;i++){
                    for(int l=0;l<10;l++){


                        fw.write(String.valueOf(rnd.nextInt(1,10))+' ');
                    }
                }
                // Cerrar
                fw.close();

        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
        }
      
       
    }
}