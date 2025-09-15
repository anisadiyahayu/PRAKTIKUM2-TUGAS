/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matematika;

/**
 *
 * @author Anisa
 */
public class Matematika implements OperasiMatematika {

    @Override 
    public int pertambahan(int a, int b) {
        return a + b;
    }

    @Override
    public int pengurangan(int a, int b) {
        return a - b;
    }
    
    @Override
    public int perkalian(int a, int b) {
        return a * b;
    }

    @Override
    public double pembagian(int a, int b) {
        return (double) a / b; 
    }
    
}
