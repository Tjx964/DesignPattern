package Flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * 享元工厂：负责创建和管理棋子对象
 */
public class ChessPieceFactory {

    private Map<String, ChessPiece> pieces = new HashMap<>();

    public ChessPiece getPiece(String color) {
        if (!pieces.containsKey(color)) {
            if ("白".equals(color)) {
                pieces.put(color, new WhitePiece());
            } else if ("黑".equals(color)) {
                pieces.put(color, new BlackPiece());
            }
        }
        return pieces.get(color);
    }


    public int getPieceCount() {
        return pieces.size();
    }
}
