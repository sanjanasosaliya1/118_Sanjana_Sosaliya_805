/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que_3;

import java.util.Hashtable;

/**
 *
 * @author root
 */

interface Featurable {
    void setForeground(String color);
    void setBackground(String color);
    void setFont(String font);

    String getForeground();
    String getBackground();
    String getFont();
}

class TableException extends Exception {
    public TableException(String message) {
        super(message);
    }
}


public class DataTable implements Featurable {

    private String[][] table;
    private int rows, cols;

    private String foreground = "Black";
    private String background = "White";
    private String font = "Default";

    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200)
            throw new TableException("Rows or Columns cannot exceed 200");

        this.rows = rows;
        this.cols = cols;
        table = new String[rows][cols];
    }

    /* -------- Table Operations -------- */

    public void insertValue(int r, int c, String value) {
        if (r >= 0 && r < rows && c >= 0 && c < cols) {
            table[r][c] = value;
            System.out.println("Value inserted successfully");
        } else {
            System.out.println("Invalid row or column index");
        }
    }

    public void displayTable() {
        System.out.println("\nTable Content:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    public void insertRow() throws TableException {
        if (rows + 1 > 200)
            throw new TableException("Maximum row limit reached");

        String[][] newTable = new String[rows + 1][cols];
        for (int i = 0; i < rows; i++)
            newTable[i] = table[i];

        table = newTable;
        rows++;
        System.out.println("Row inserted");
    }

    public void insertColumn() throws TableException {
        if (cols + 1 > 200)
            throw new TableException("Maximum column limit reached");

        String[][] newTable = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                newTable[i][j] = table[i][j];

        table = newTable;
        cols++;
        System.out.println("Column inserted");
    }

    public void deleteRow(int r) {
        if (r < 0 || r >= rows) {
            System.out.println("Invalid row index");
            return;
        }

        String[][] newTable = new String[rows - 1][cols];
        for (int i = 0, k = 0; i < rows; i++) {
            if (i != r)
                newTable[k++] = table[i];
        }
        table = newTable;
        rows--;
        System.out.println("Row deleted");
    }

    public void deleteColumn(int c) {
        if (c < 0 || c >= cols) {
            System.out.println("Invalid column index");
            return;
        }

        String[][] newTable = new String[rows][cols - 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0, k = 0; j < cols; j++) {
                if (j != c)
                    newTable[i][k++] = table[i][j];
            }
        }
        table = newTable;
        cols--;
        System.out.println("Column deleted");
    }

    /* -------- Populate using Hashtable -------- */
    public void populateFromHashtable(Hashtable<Integer, String> ht) {
        int index = 0;
        for (int key : ht.keySet()) {
            int r = index / cols;
            int c = index % cols;
            if (r < rows)
                table[r][c] = ht.get(key);
            index++;
        }
        System.out.println("Table populated from Hashtable");
    }

    /* -------- Featurable Methods -------- */
    public void setForeground(String color) { foreground = color; }
    public void setBackground(String color) { background = color; }
    public void setFont(String font) { this.font = font; }

    public String getForeground() { return foreground; }
    public String getBackground() { return background; }
    public String getFont() { return font; }
}
