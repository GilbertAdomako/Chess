package CSCI1933P2;

public class King extends Piece {

    public King(int row, int col, boolean isBlack) {
        super.row = row;
        super.col = col;
        super.isBlack = isBlack;

        public boolean isMoveLegal (Board board,int endRow, int endCol){
            if (board.verifySourceAndDestination(row, col, endRow, endCol, isBlack)) {
                if (board.verifyAdjacent(row, col, endRow, endCol)) {
                    if (Math.abs(endRow - row) <= 1 && Math.abs(endCol - col) <= 1) {
                        return true;
                    }
                }
            }
            return false;

        }
    }
}


