package Tasks.Recursion.Sudoku;

import javax.swing.*;
import java.awt.*;

public class Sudoku {

    static SudokuPanel panel;
    static int[][] sudoku = {    // 0  1  2    3  4  5     6  7  8
                            {5, 3, 0,   0, 7, 0,    0, 0, 0}, //0
                            {6, 0, 0,   1, 9, 5,    0, 0, 0}, //1
                            {0, 9, 8,   0, 0, 0,    0, 6, 0}, //2
        
                            {8, 0, 0,   0, 6, 0,    0, 0, 3}, //3
                            {4, 0, 0,   8, 0, 3,    0, 0, 1}, //4
                            {7, 0, 0,   0, 2, 0,    0, 0, 6}, //5
        
                            {0, 6, 0,   0, 0, 0,    2, 8, 0}, //6
                            {0, 0, 0,   4, 1, 9,    0, 0, 5}, //7
                            {0, 0, 0,   0, 8, 0,    0, 7, 9}  //8
};

    public static void drawSudoku() {

        System.out.println();
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");

        for (int row = 0; row < sudoku.length; row++) {

            for (int col = 0; col < sudoku[0].length; col++) {

                System.out.print("| " + sudoku[row][col] + " ");

                if ((col + 1) % 3 == 0) {
                    System.out.print("|    ");
                }
            }

            System.out.println();

            if ((row + 1) % 3 == 0) {
                System.out.println(" ");
            }
        }
    }
                        
    public static void showFrame() {

        panel.repaint();

        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }          
                        
                        
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Sudoku");

            panel = new SudokuPanel(sudoku);

            frame.add(panel);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            new Thread(() -> Sudoku()).start();
        });
                            
                            
	
}
    
    public static boolean Sudoku(){
        for(int row = 0; row < sudoku.length; row++){
            for(int col = 0; col < sudoku[0].length; col++){
                if(sudoku[row][col] == 0){
                    for (int num = 1; num <= 9; num++){
                        if (isValidNumber(row,col, num)){
                            sudoku[row][col] = num;
                            drawSudoku();
                            showFrame();
                            if(Sudoku()){
                                return true;    
                            }
                            
                            sudoku[row][col] = 0;
                            drawSudoku();    
                            showFrame();
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isValidNumber(int row, int col, int num) {

        // Check rows
        for (int i = 0; i < sudoku[0].length; i++) {
            if (i != col && sudoku[row][i] == num) {
                return false;
            }
        }

        // Check columns
        for (int i = 0; i < sudoku.length; i++) {
            if (i != row && sudoku[i][col] == num) {
                return false;
            }
        }

        // Check boxes
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                int currentRow = boxRow + i;
                int currentCol = boxCol + j;

                if (currentRow == row && currentCol == col) {
                    continue;
                }

                if (sudoku[currentRow][currentCol] == num) {
                    return false;
                }
            }
        }

        return true;
    }
                        
                        
                        
                        
                        
    public static void drawCell(Graphics2D g, int number){
        //background
        g.setColor(Color.WHITE);
        g.fillRect(0,0,50,50);
                            
        //border
        g.setColor(Color.BLACK);
        g.drawRect(0,0,50,50);
                            
        if(number != 0){
            g.setFont(new Font("Arial", Font.BOLD, 24));
            String text = String.valueOf(number);
            g.drawString(text, 20,32);
        }                            
    }
                        
                        
                        
                        
                        
                        
                        
                        
                        
    
}