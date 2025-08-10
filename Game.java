package CSCI1933P2;
import java.util.Scanner;
public class Game {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Board b;
        boolean turn = false;
        b = new Board();
        Fen.load("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR", b);
        while (b.isGameOver() == false) {
            System.out.println(b.toString());
            if (turn == false) {
                System.out.println("It is currently white's turn to play. What is your move. \n(format: \n[start row] \n[start col] \n[end row] \n[end col]");
            }
            else {
                System.out.println("It is currently black's turn to play. What is your move. \n(format: \n[start row] \n[start col] \n[end row] \n[end col]");
            }
            int startRow = s.nextInt();
            int startCol = s.nextInt();
            int endRow = s.nextInt();
            int endCol = s.nextInt();
            while (b.getPiece(startRow, startCol) == null){
                System.out.println("Must have piece there.");
                startRow = s.nextInt();
                startCol = s.nextInt();
                endRow = s.nextInt();
                endCol = s.nextInt();
            }
            while (b.getPiece(startRow, startCol).isBlack != turn) {
                System.out.println("Wrong color try again.");
                startRow = s.nextInt();
                startCol = s.nextInt();
                endRow = s.nextInt();
                endCol = s.nextInt();
            }

            while (startRow < 0 || startRow >= 8 || startCol < 0 || startCol >= 8 || endRow < 0 || endRow >= 8 || endCol < 0 || endCol >= 8 ||  b.movePiece(startRow,  startCol, endRow, endCol) == false) {
                System.out.println("invalid move, try again");
                startRow = s.nextInt();
                startCol = s.nextInt();
                endRow = s.nextInt();
                endCol = s.nextInt();
            }
            turn = !turn;
        }
        System.out.println("Game Over");
    }
}
