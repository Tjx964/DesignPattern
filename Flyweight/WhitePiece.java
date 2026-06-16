package Flyweight;

/**
 * 具体享元：白棋子
 */
public class WhitePiece implements ChessPiece {

    private String color = "白";

    @Override
    public void display(int x, int y) {
        System.out.println("把白棋子放在 (" + x + "," + y + ") 的位置");
    }
}

