package Tasks.Recursion.Sudoku;
import javax.swing.*;
import java.awt.*;

public class SudokuPanel extends JPanel {
    
    private int[][] sudoku;

    public SudokuPanel(int[][] sudoku) {
        this.sudoku = sudoku;
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

       
        for(int col = 0; col < this.sudoku.length; col++){
            for(int row = 0; row < this.sudoku[0].length; row++){
                g2.translate(col * 50, row * 50);
                Sudoku.drawCell(g2, this.sudoku[row][col]);
                g2.translate(-col * 50, -row * 50);
            }
        }
        
    }
    
    @Override
    public Dimension getPreferredSize(){
        return new Dimension(450,450);
    }
    
}