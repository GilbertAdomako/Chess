public class Knight extends Piece {

    public Knight(int row, int col, boolean isBlack) {
        super(row, col, isBlack);
    }

    public boolean isMoveLegal(Board board, int endRow, int endCol) {
        if (board.verifySourceAndDestination(row, col, endRow, endCol, isBlack)) {
            int rowDiff = Math.abs(endRow - row);
            int colDiff = Math.abs(endCol - col);
            if ((rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2)) {
                return true;
            }
        }
        return false;
    }
}
