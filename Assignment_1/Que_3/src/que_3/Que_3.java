/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que_3;

import java.util.Hashtable;
import java.util.Scanner;

/**
 *
 * @author root
 */
public class Que_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        DataTable dt;

        try {
            System.out.print("Enter rows: ");
            int r = sc.nextInt();
            System.out.print("Enter columns: ");
            int c = sc.nextInt();
            dt = new DataTable(r, c);
        } catch (TableException e) {
            System.out.println(e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n1.Insert Value");
            System.out.println("2.Display Table");
            System.out.println("3.Insert Row");
            System.out.println("4.Insert Column");
            System.out.println("5.Delete Row");
            System.out.println("6.Delete Column");
            System.out.println("7.Set Features");
            System.out.println("8.Populate using Hashtable");
            System.out.println("9.Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            try {
                switch (ch) {
                    case 1:
                        System.out.print("Row Column Value: ");
                        int row = sc.nextInt() - 1;   // FIXED
                        int col = sc.nextInt() - 1;   // FIXED
                        String val = sc.next();
                        dt.insertValue(row, col, val);
                        break;

                    case 2:
                        dt.displayTable();
                        break;

                    case 3:
                        dt.insertRow();
                        break;

                    case 4:
                        dt.insertColumn();
                        break;

                    case 5:
                        System.out.print("Row index: ");
                        dt.deleteRow(sc.nextInt() - 1);
                        break;

                    case 6:
                        System.out.print("Column index: ");
                        dt.deleteColumn(sc.nextInt() - 1);
                        break;

                    case 7:
                        System.out.print("Foreground Background Font: ");
                        dt.setForeground(sc.next());
                        dt.setBackground(sc.next());
                        dt.setFont(sc.next());
                        System.out.println("Features updated");
                        break;

                    case 8:
                        Hashtable<Integer, String> ht = new Hashtable<>();
                        ht.put(1, "A");
                        ht.put(2, "B");
                        ht.put(3, "C");
                        dt.populateFromHashtable(ht);
                        break;

                    case 9:
                        System.exit(0);
                }
            } catch (TableException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
}
