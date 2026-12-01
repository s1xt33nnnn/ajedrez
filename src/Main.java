public class Main {
    public static void main(String[] args) {
        Game g = new Game();
        System.out.println(g);
        Movement m = new Movement(new Piece(Color.WHITE,TypeOfPiece.PAWN),'C','C',2,3);
        g.movePiece(m);
        System.out.println(g);
    }
}
