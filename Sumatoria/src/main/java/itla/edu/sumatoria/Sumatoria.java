/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package itla.edu.sumatoria;

/**
 *
 * @author Diosangel
 */
public class Sumatoria {

    public static void main(String[] args) {
        
        int contador = 0;
        int sumatoria = 0;
        
        do{
            sumatoria += contador;
            contador += 1;
        
        }while(contador <= 50);
        
        System.out.println(sumatoria);
    }
}
