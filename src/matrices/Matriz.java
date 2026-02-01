/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package matrices;

import java.awt.Dimension;
import java.util.Random;

/**
 *
 * @author galvez
 */
public class Matriz {
    private int[][]datos;
    private Random rnd = new Random();
    
    public Matriz(int filas, int columnas, boolean inicializarAleatorio){
        datos = new int[columnas][];
        for(int i=0; i<columnas; i++){
            datos[i] = new int[filas];
            if (inicializarAleatorio)
                for(int j=0; j<filas; j++)
                    datos[i][j] = rnd.nextInt(100);
        }
    }
    public Matriz(Dimension d, boolean inicializarAleatorio){
        this(d.height, d.width, inicializarAleatorio);
    }
    
    public Dimension getDimension(){
        return new Dimension(datos.length, datos[0].length);
    }
    
    public static Matriz sumarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles { 
        if(! a.getDimension().equals(b.getDimension())) throw new DimensionesIncompatibles("La suma de matrices requiere matrices de las mismas dimensiones");        
        int i, j, filasA, columnasA; 
        filasA = a.getDimension().height; 
        columnasA = a.getDimension().width; 
        Matriz matrizResultante = new Matriz(filasA, columnasA, false);
        for (j = 0; j < filasA; j++) { 
            for (i = 0; i < columnasA; i++) { 
                matrizResultante.datos[i][j] += a.datos[i][j] + b.datos[i][j]; 
            } 
        } 
        return matrizResultante; 
    } 

    public static Matriz multiplicarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles {
        int filasA = a.getDimension().height;
        int columnasA = a.getDimension().width;
        int filasB = b.getDimension().height;
        int columnasB = b.getDimension().width;

        if (columnasA != filasB) {
            throw new DimensionesIncompatibles("La multiplicación de matrices requiere que las columnas de A coincidan con las filas de B");
        }

        Matriz matrizResultante = new Matriz(filasA, columnasB, false);
        for (int fila = 0; fila < filasA; fila++) {
            for (int columna = 0; columna < columnasB; columna++) {
                int acumulador = 0;
                for (int k = 0; k < columnasA; k++) {
                    acumulador += a.datos[k][fila] * b.datos[columna][k];
                }
                matrizResultante.datos[columna][fila] = acumulador;
            }
        }
        return matrizResultante;
    }

    public static Matriz invertirMatriz(Matriz a) {
        int filasA = a.getDimension().height;
        int columnasA = a.getDimension().width;

        Matriz matrizResultante = new Matriz(columnasA, filasA, false);
        for (int fila = 0; fila < filasA; fila++) {
            for (int columna = 0; columna < columnasA; columna++) {
                matrizResultante.datos[fila][columna] = a.datos[columna][fila];
            }
        }
        return matrizResultante;
    }

    @Override
    public String toString(){
        String ret = "";
        ret += "[\n";
        for (int i = 0; i < getDimension().width; i++) {
            ret += "(";
            for (int j = 0; j < getDimension().height; j++) {  
                ret += String.format("%3d", datos[i][j]); 
                if (j != getDimension().height - 1) ret += ", ";
            } 
            ret += ")";
            if (i != getDimension().width - 1) ret += ",";
            ret += "\n";
        } 
        ret += "]\n";
        return ret;
    }
}
