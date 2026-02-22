/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.uv.fiee.iinf.paradigmas.code;

/**
 *
 * @author celgl
 */
public class Actividad3 {

    //metodo imprimir
    public static <T> void imprimir(T[] vector) {
        
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + " ");
        }
        System.out.println();
}
     
    public static void main(String[] args) {
        //int
        Integer[] intVector = {101, 99, 12, 19, 21, 111, 345, 25, 77, 81};
        System.out.println("\n");
        imprimir(intVector);
        Integer[] resultInt=Utils.ordena(intVector);
        System.out.println("Integer ordenado:");
        imprimir(resultInt);
        
        //float
        Float[] floatVector = {19.1f, 456.6f, 23.45f, 12.34f, 11.11f, 354.55f, 78.45f, 28.33f, 45.99f, 108.88f};
        System.out.println("\n");
        imprimir(floatVector);
        Float[] resultFloat=Utils.ordena(floatVector);
        System.out.println("Float ordenado:");
        imprimir(resultFloat);
        
        //String no funciona
        String[] strVector = {"zz", "aa", "cc", "hh", "bb", "ee", "ll"};
        // SI SE DESCOMENTA LA SIGUIENTE LINEA FALLA PORQUE NO ACEPTA STRING
        //String[] resultStr=Utils.ordena(strVector);
    }
}