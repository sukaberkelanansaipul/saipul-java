/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package saipul;

import javax.swing.JOptionPane;

/**
 *
 * @author ThinkPad
 */
public class Saipul {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int data[][] = {
        {4, 6, 4, 2, 8, 4, 2, 10},
        {4, 6, 4, 2, 8, 4, 2, 10}};
        for (int[] data1 : data){
            for (int j =0; j<data[0].length; j++ ){
                System.out.print(data1 [j] + "");
            }
            System.out.print("\n");
        }
        int total = 0;
        int jumlahelemen = 0;
        for (int i = 0; i<data.length; i++){
            for (int j = 0; j<data[i].length; j++){
        int nilai = data [i][j];
        total += nilai;
        jumlahelemen++;
        }
    }
        double rataRata = total / jumlahelemen;
        System.out.println("total nilai"+ total );
        System.out.println("jumlahelemen"+ jumlahelemen );
        System.out.println("rataRata"+ rataRata );
        
        String cariStr = 
            JOptionPane.showInputDialog("Masukkan nilai yang dicari:");
    int cari = Integer.parseInt(cariStr);
    String baruStr =
            JOptionPane.showInputDialog("Msukkan nilai penggnati:");
    int baru = Integer.parseInt(baruStr);
    
    for (int a = 0; a < data.length; a++){
        for (int b = 0;b < data[a].length;b++){
        if (data[a][b] == cari){
            data[a][b] = baru;
        }
        System.out.print(data[a][b]+ "");
            }
        System.out.print("\n");
}
}
}
