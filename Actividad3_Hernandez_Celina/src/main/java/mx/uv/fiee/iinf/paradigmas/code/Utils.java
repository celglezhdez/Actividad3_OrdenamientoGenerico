/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.uv.fiee.iinf.paradigmas.code;

/**
 *
 * @author celgl
 */
public class Utils {
    //metodo principal manda a llamar el meotod de ordenamiento
    public static <T extends Number> T[] ordena(T[] vector) {
        quickSort(vector, 0, vector.length - 1);
        return vector;
    }

    //metodo que ordena 
    public static <T extends Number> void quickSort(T[] vector, int inicio, int fin) {

        if (inicio < fin) {//ya terminamos

            int pivote = pivote(vector, inicio, fin);//obtiene la posicion del "pivote"

            quickSort(vector, inicio, pivote - 1);//ordena la parte izquierda del pivote
            quickSort(vector, pivote + 1, fin);//ordena la parte derecha del pivote
        }
    }

    //metodo para obtener el pivote
    public static <T extends Number> int pivote(T[] vector, int inicio, int fin) {

        T pivote = vector[fin];//ultimo elemento como pivote a ordenar
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {//recorre el arreglo

            if (vector[j].doubleValue() <= pivote.doubleValue()) {//se convierte a double y se verfifca si es menor
                //si es menor se va a la izquierda
                i++;

                T temp = vector[i];
                vector[i] = vector[j];
                vector[j] = temp;
            }
        }
        //se pone el pivote en su posicion
        T temp = vector[i + 1];
        vector[i + 1] = vector[fin];
        vector[fin] = temp;

        return i + 1;
    }
}