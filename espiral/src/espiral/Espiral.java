/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espiral;

/**
 *
 * @author Aprendiz
 */
public class Espiral {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n = 5;
        String[][] espiral =new String [n][n];
        int top = 0,bottom = n-1,left = 0,right= n-1;
        while (top <=bottom && left <=right){
        for (int col = left; col<=right; col++) {
            espiral[top][col] = "*";
        }
        for (int fila = top; fila<=bottom ; fila++) {
            espiral[fila][right] = "*";
                //si fila != 0 and fila == length  && col == length-1--> 
         }
        
        for (int col = right; col >=left; col--) {
            espiral[bottom][col]= "*";
        }
        for (int fila = bottom; fila>=top; fila--) {
            espiral[fila][left] = "*";
        }
        top++;
        bottom--;
        left++;
        right--;
 
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(espiral[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
