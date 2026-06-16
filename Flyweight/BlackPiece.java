package Flyweight;

/**
 * 具体享元：黑棋子
 */
public class BlackPiece implements ChessPiece {

    private String color = "黑";

    @Override
    public void display(int x, int y) {
        System.out.println("把黑棋子放在 (" + x + "," + y + ") 的位置");
    }
}
