public class Board {
    private Piece[][] pieces;

    public Board(Piece[][] pieces) {
        pieces = new Piece[8][8];
        for (int i = 2; i <= 5; i++) {
            for (int j = 1; j < pieces[0].length; j++) {
                pieces[i][j] = null;
            }
        }
    }
}
