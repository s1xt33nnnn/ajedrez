public class Movement {
    public Piece piece;
    public char columnOrig, columnDest;
    public int rowOrig, rowDest;

    public Movement(Piece piece, char columnOrig, char columnDest, int rowOrig, int rowDest) {
        this.piece = piece;
        this.columnOrig = columnOrig;
        this.columnDest = columnDest;
        this.rowOrig = rowOrig;
        this.rowDest = rowDest;
    }

    @Override
    public String toString() {
        return piece + " from " + columnOrig + rowOrig + " to " + columnDest + rowDest;
    }
}
