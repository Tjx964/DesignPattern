package Memento;


public class OriginatorChess {
    private String label;
    private int x;
    private int y;

    public OriginatorChess(String label, int x, int y) {
        this.label = label;
        this.x = x;
        this.y = y;
    }


    public MementoChess createMemento() {
        return new MementoChess(label, x, y);
    }


    public void restore(MementoChess memento) {
        this.label = memento.getLabel();
        this.x = memento.getX();
        this.y = memento.getY();
    }


    public void move(int newX, int newY) {
        this.x = newX;
        this.y = newY;
        System.out.println(label + " 移动到 (" + newX + "," + newY + ")");
    }

    public void show() {
        System.out.println(label + " 当前位置：(" + x + "," + y + ")");
    }
}
