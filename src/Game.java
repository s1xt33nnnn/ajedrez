public class Game {
    public Board board;
    public Movement[] movements;
    private int numMovement;
    public Game(){
        board = new Board();
        movements = new Movement[10000000];
        for (int i = 0; i < movements.length; i++) {
            movements[i] = null;
        }
    }

    public void movePiece (Movement movement){
        board.movePiece(movement);
        movements[numMovement] =movement;
        numMovement++;
    }

    @Override
    public String toString() {
        String s ="";
        s+= board.toString();
        for (int i = 0; i < numMovement; i++) {
            s += movements[i].toString() + "\n";
        }
        return s;
    }
}
