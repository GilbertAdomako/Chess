public class Rook extends Piece {

    public Rook(int row, int col, boolean isBlack) {
        super.row = row;
        super.col = col;
        super.isBlack = isBlack;
    }

    public boolean isMoveLegal(Board board, int endRow, int endCol) {
        if (board.verifySourceAndDestination(row, col, endRow, endCol, isBlack)) {
            if (board.verifyVertical(row, col, endRow, endCol) ||
                    board.verifyHorizontal(row, col, endRow, endCol)) {
                return true;
            }
        }
        return false;
    }
}
