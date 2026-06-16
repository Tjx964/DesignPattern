package Memento;

import java.util.ArrayList;
import java.util.List;


public class CaretakerChess {
    private List<MementoChess> memList = new ArrayList<>();


    public void addMemento(MementoChess memento) {
        memList.add(memento);
    }

    public MementoChess getMemento(int index) {
        return memList.get(index);
    }
}
