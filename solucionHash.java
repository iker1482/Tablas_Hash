/*
* @author ikerab
*/
import java.io.File;
import java.util.Scanner;

public class solucionHash {
    private EE_Dobled[] listaH;
    private final int TAM = 100_003; // tamaño primo grande

    // Constructor: inicializa la tabla hash
    public solucionHash() {
        this.listaH = new EE_Dobled[TAM];
    }

    /* Función hash: suma los 10 valores y aplica módulo del tamaño */
    public int funcionHash(int[] columna) {
        int suma = 0;
        for (int i = 0; i < 10; i++)
            suma += columna[i];
        return suma%TAM;
    }

    // Inserta una fila en la tabla hash
    public void inserta(int[] columna) {
        int x = funcionHash(columna);

        // Copia manual del arreglo
        int[] copia = new int[10];
        for (int i = 0; i < 10; i++) {
            copia[i] = columna[i];
        }

    Resultados resultados = new Resultados(copia);

    if (listaH[x] == null) {
        EE_Dobled nuevo = new EE_Dobled();
        nuevo.agregaFinal(resultados);
        listaH[x] = nuevo;
    } else {
        listaH[x].agregaFinal(resultados);
    }
}

    // Cuenta cuántos renglones completos están repetidos
    public int repetidos(){
        int total = 0;

        for (int b = 0; b < listaH.length; b++) {
            if (listaH[b] == null) continue;

            for (NodoDo<Resultados> i = listaH[b].getPrimero(); i != null; i = i.getSig()) {
                // ¿ya apareció antes en el bucket?
                boolean yaAparecio = false;
                for (NodoDo<Resultados> p = listaH[b].getPrimero(); p != i && !yaAparecio; p = p.getSig()) {
                    if (p.getDato().compareTo(i.getDato()) == 0) yaAparecio = true;
                }
                if (yaAparecio) continue;

                // contar copias hacia adelante (incluye i)
                int grupo = 1;
                for (NodoDo<Resultados> j = i.getSig(); j != null; j = j.getSig()) {
                    if (i.getDato().compareTo(j.getDato()) == 0) grupo++;
                }
                if (grupo >= 2) total += grupo;
            }
        }
        return total;
    }

    public String imprime() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listaH.length; i++) {
            if (listaH[i] != null) {
                sb.append("Bucket ").append(i).append(":\n");
                sb.append(listaH[i].toString()).append('\n');
            }
        }
        return sb.toString();
    }

    // Main de prueba
    public static void main(String[] args) {
        pruebasDeLineal p=new pruebasDeLineal();
        p.genradorValores2();
        File arch = new File("salida.txt");
        try (Scanner lec = new Scanner(arch)) {
            int tmp = lec.nextInt();        // número de filas
            solucionHash lista = new solucionHash();

            for (int i = 0; i < tmp; i++) {
                int[] columna = new int[10];
                for (int l = 0; l < 10; l++) {
                    if (lec.hasNextInt()) {
                        columna[l] = lec.nextInt();
                    } else {
                        throw new RuntimeException("Faltan enteros en el archivo para llenar la matriz.");
                    }
                }
                lista.inserta(columna);
            }

        long inicio = System.nanoTime();
        System.out.println("Número de renglones repetidos: " + lista.repetidos());
        long fin = System.nanoTime();
        double tiempoMs = (fin - inicio) / 1_000_000.0; 
        System.out.println("Filas: " + tmp + "  Tiempo: " + tiempoMs + " ms");



        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
