/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ikerab
 */
public class Resultados implements Comparable<Resultados>{ //Se implementa la clase Comparable pora que el objeto sea comparable
    private int[]resultados;
    
    //Constructor vacio de los resultados del paciente 
    public Resultados(){ 
        resultados= new int[10];
    }
    //Constructor de los resultados del paciente que acepta como parametro un arreglo de enteros
    public Resultados(int[]resultados){
        this.resultados=resultados;
    }
    //Funcion que regresa un entero de la lista dada una posicion especifica
    public int getDato_Pos(int x){
        return resultados[x];
    }
    /*
    *El override se genera por la implementacion de la clase Comparable. 
    *El metodo compara valor por valor de los resultados, acepta como parametro otros resultados.
    */
    @Override
    public int compareTo(Resultados otro) {
        int i;
        for(i=0;i<resultados.length;i++){
            if(this.resultados[i]!=otro.getDato_Pos(i))
                return 1; //Son distintos los resultados de los pacientes
        }
        return 0; //Son iguales los resultados de los pacientes
    }
    
}
