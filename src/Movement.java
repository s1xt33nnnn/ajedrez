public class Movement {
    public Piece piece;
    public char columnOrig, columnDest;
    public int rowOrig, rowDest;

    @Override
    public String toString() {
        return piece + " from " + columnOrig + rowOrig + " to " + columnDest + rowDest;
    }
}
