public class Piece {
    private Color color;
    private TypeOfPiece typeOfPiece;

    public Piece(Color color, TypeOfPiece typeOfPiece) {
        this.color = color;
        this.typeOfPiece = typeOfPiece;
    }

    @Override
    public String toString() {
        String s = "";
        s += color + " " + typeOfPiece;
        return s;
    }
}
