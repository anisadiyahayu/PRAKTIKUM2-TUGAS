/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lagu;

/**
 *
 * @author Anisa
 */
    public class lagubingo {
    String lyrics;

    public lagubingo(String lyrics) {
        this.lyrics = lyrics;
    }

    public void sing() {
        System.out.println(lyrics);
    }

    public static void main(String[] args) {
        String base = "There was a farmer who had a dog,\n" +
                      "And Bingo was his name-o.\n";

        String name = "BINGO";

        for (int i = 0; i <= name.length(); i++) {
            System.out.println(base);
           
            String line = "";
            for (int j = 0; j < name.length(); j++) {
                if (j < i) {
                    line += "(clap) ";
                } else {
                    line += name.charAt(j) + " ";
                }
            }
         
            for (int k = 0; k < 3; k++) {
                System.out.println(line.trim());
            }
            System.out.println("And Bingo was his name-o.\n");
        }
    }
}
