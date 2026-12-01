public class Board {
    private Piece[][] pieces;

    public Board() {
        pieces = new Piece[8][8];
        for (int i = 2; i <= 5; i++) {
            for (int j = 0; j < pieces[0].length; j++) {
                pieces[i][j] = null;
            }
        }
        for (int i = 0; i < pieces[0].length; i++) {
            pieces[1][i] = new Piece(Color.WHITE, TypeOfPiece.PAWN);
            pieces[6][i] = new Piece(Color.BLACK, TypeOfPiece.PAWN);
        }
        //NO NIGGAS
        pieces[0][0] = new Piece(Color.WHITE, TypeOfPiece.TOWER);
        pieces[0][1] = new Piece(Color.WHITE, TypeOfPiece.KNIGHT);
        pieces[0][2] = new Piece(Color.WHITE, TypeOfPiece.BISHOP);
        pieces[0][3] = new Piece(Color.WHITE, TypeOfPiece.KING);
        pieces[0][4] = new Piece(Color.WHITE, TypeOfPiece.QUEEN);
        pieces[0][5] = new Piece(Color.WHITE, TypeOfPiece.BISHOP);
        pieces[0][6] = new Piece(Color.WHITE, TypeOfPiece.KNIGHT);
        pieces[0][7] = new Piece(Color.WHITE, TypeOfPiece.TOWER);
        //NIGGAS
        pieces[7][0] = new Piece(Color.BLACK, TypeOfPiece.TOWER);
        pieces[7][1] = new Piece(Color.BLACK, TypeOfPiece.KNIGHT);
        pieces[7][2] = new Piece(Color.BLACK, TypeOfPiece.BISHOP);
        pieces[7][3] = new Piece(Color.BLACK, TypeOfPiece.KING);
        pieces[7][4] = new Piece(Color.BLACK, TypeOfPiece.QUEEN);
        pieces[7][5] = new Piece(Color.BLACK, TypeOfPiece.BISHOP);
        pieces[7][6] = new Piece(Color.BLACK, TypeOfPiece.KNIGHT);
        pieces[7][7] = new Piece(Color.BLACK, TypeOfPiece.TOWER);
    }


    @Override
    public String toString() {
        String s = "";
        for (int i = pieces.length - 1; i >= 0; i--) {
            s += (i + 1) + " ";
            for (int j = 0; j < pieces[0].length; j++) {
                if (pieces[i][j] == null) {
                    s += "|  " + " |";
                } else {
                    s += "| " + pieces[i][j].getIcon() + " |";
                }
            }
            s += "\n" + "  ----------------------------------------" + "\n";
        }
        s += " ";
        for (char c = 'A'; c <= 'H'; c++) {
            s += "   " + c + " ";
        }

        return s;
    }

    public boolean movePiece(Movement movement) {
        int originCol = movement.columnOrig - 64;
        int endCol = movement.columnDest - 64;

        if (!pieces[movement.rowDest - 1][originCol - 1].toString().equals(movement.piece.toString())
                || movement.rowOrig < 1 || movement.rowOrig > 8 ||
                originCol < 1 || originCol > 8 ||
                movement.rowDest < 1 || movement.rowDest > 8 ||
                endCol < 1 || endCol > 8) {
            return false;
        }
        pieces[movement.rowDest - 1][endCol - 1] = movement.piece;
        pieces[movement.rowOrig - 1][originCol - 1] = null;
        return true;
    }
}
