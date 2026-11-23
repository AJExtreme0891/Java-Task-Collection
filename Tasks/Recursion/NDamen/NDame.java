package Tasks.Recursion.NDamen;

public class NDame {
    static int[][] board;


    public static void main(String[] args) {


        createBoard(8);

        if (setze(0)) {
            System.out.println("Finished Successfully");
        } else {
            System.out.println("No solution found.");
        }

    }


    public static void createBoard(int size) {
        board = new int[size][size];

    }

    public static boolean setze(int col) {
        if (col == board[0].length) {
            return true;
        }

        for (int row = 0; row < board.length; row++) {
            if (sicher(col, row)) {
                board[row][col] = 1;
                drawBoard();
                if (setze(col + 1)) {
                    return true;
                }
                board[row][col] = 0;
                drawBoard();
            }
        }
        return false;
    }


    public static boolean sicher(int col, int row) {

        for (int i = 0; i < col; i++) {

            // Same row
            if (board[row][i] == 1) {
                return false;
            }

            // Same diagonal
            for (int j = 0; j < board.length; j++) {
                if (board[j][i] == 1 &&
                        Math.abs(row - j) == Math.abs(col - i)) {
                    return false;
                }
            }
        }

        return true;
    }


    public static void drawBoard() {
        System.out.println(" ");
        System.out.println(" ");
        for (int row = 0; row < board.length; row++) {

            System.out.print("|");

            for (int col = 0; col < board[row].length; col++) {

                if (board[row][col] == 1) {
                    System.out.print(" Q |");
                } else {
                    System.out.print("   |");
                }
            }

            System.out.println();

            for (int i = 0; i < board.length; i++) {
                System.out.print("+---");
            }

            System.out.println("+");

        }
    }

}
