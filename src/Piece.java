public class Piece {
    private Color color;
    private TypeOfPiece typeOfPiece;

    public Piece(Color color, TypeOfPiece typeOfPiece) {
        this.color = color;
        this.typeOfPiece = typeOfPiece;
    }

    public Color getColor() {
        return color;
    }

    public TypeOfPiece getTypeOfPiece() {
        return typeOfPiece;
    }

    public String getIcon() {
        switch (typeOfPiece) {
            case KING:
                return color == Color.WHITE ? "♔" : "♚";
            case QUEEN:
                return color == Color.WHITE ? "♕" : "♛";
            case BISHOP:
                return color == Color.WHITE ? "♗" : "♝";
            case KNIGHT:
                return color == Color.WHITE ? "♘" : "♞";
            case TOWER:
                return color == Color.WHITE ? "♖" : "♜";
            case PAWN:
                return color == Color.WHITE ? "♙" : "♟";
        }
        return " ";
    }

    @Override
    public String toString() {
        String s = "";
        s += color + " " + typeOfPiece;
        return s;
    }
}
