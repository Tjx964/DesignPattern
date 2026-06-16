package Memento;

public class ClientClass {
    public static void main(String[] args) {

        OriginatorChess chess = new OriginatorChess("车", 1, 1);
        chess.show();


        CaretakerChess caretaker = new CaretakerChess();


        chess.move(3, 3);
        caretaker.addMemento(chess.createMemento()); // 保存移动后的状态

        chess.move(5, 5);
        caretaker.addMemento(chess.createMemento());

        chess.move(7, 7);
        caretaker.addMemento(chess.createMemento());


        System.out.println("\n--- 悔棋，恢复到第2步状态 ---");
        chess.restore(caretaker.getMemento(1));
        chess.show();


        System.out.println("--- 再悔一步，恢复到第1步状态 ---");
        chess.restore(caretaker.getMemento(0));
        chess.show();
    }
}
