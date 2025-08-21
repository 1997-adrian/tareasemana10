/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tereasemana10;

/**
 *
 * @author User
 */
public class Tereasemana10 {

    public static void main(String[] args) {
      
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int j = 0; j < m[0].length; j++) {
            int sumaCol = 0;
            for (int i = 0; i < m.length; i++) {
                sumaCol += m[i][j];
            }
            System.out.println("Suma columna " + j + ": " + sumaCol);
        }
    }
}