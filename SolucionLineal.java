import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SolucionLineal {
    int[][] matriz;
    int nvalores;
    public SolucionLineal(String l){
        
        try {
            File arch=new File(l);
            Scanner sc = new Scanner(arch);

            // First line has the number of rows
            nvalores = sc.nextInt();
            matriz = new int[nvalores][10];

            // Read nvalores rows of 10 integers each
            for (int i = 0; i < nvalores; i++) {
                for (int j = 0; j < 10; j++) {
                    matriz[i][j] = sc.nextInt();
                }
            }

            sc.close();
        } catch (FileNotFoundException e) {
            System.err.println("Archivo no encontrado: " + e.getMessage());
        }

    }

    public int getNvalores() {
        return nvalores;
    }

    public String checarArr() {
     int repetidos = 0;

        for (int i = 0; i < nvalores; i++) {
            // ya apareció antes?
            boolean yaAparecio = false;
            for (int p = 0; p < i && !yaAparecio; p++) {
                int c = 0;
                while (c < 10 && matriz[i][c] == matriz[p][c]) c++;
                if (c == 10) yaAparecio = true;
            }
            if (yaAparecio) continue;

            // contar copias hacia adelante (incluye i)
            int grupo = 1;
            for (int m = i + 1; m < nvalores; m++) {
                int c = 0;
                while (c < 10 && matriz[i][c] == matriz[m][c]) c++;
                if (c == 10) grupo++;
            }
            if (grupo >= 2) repetidos += grupo;
        }

        return "La cant de renglones repetidos en la matriz es: " + repetidos;
    }
    
    @Override

    public String toString() {
        if (matriz == null) return "(matriz vacía)";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < matriz.length; i++) {          // filas
            for (int j = 0; j < matriz[i].length; j++) {   // columnas
                sb.append(matriz[i][j]).append('\t');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
