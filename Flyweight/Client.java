package Flyweight;

public class Client {
    public static void main(String[] args) {

        ChessPieceFactory factory = new ChessPieceFactory();


        ChessPiece white1 = factory.getPiece("白");
        white1.display(17, 2);


        ChessPiece black1 = factory.getPiece("黑");
        black1.display(8, 12);


        ChessPiece white2 = factory.getPiece("白");
        white2.display(14, 1);


        System.out.println("总共棋子对象个数是：" + factory.getPieceCount());
    }
}
