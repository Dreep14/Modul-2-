package org.example.controller.state;

import org.example.controller.action.AppAction;
import java.util.ArrayDeque;
import java.util.Deque;

public class UndoMachine {

    private final Deque<AppAction> undoList = new ArrayDeque<>();
    private final Deque<AppAction> redoList = new ArrayDeque<>();

    public void executeUndo() {
        if (!undoList.isEmpty()) {
            AppAction action = undoList.pop();
            action.unexecute();
            redoList.push(action);
        }
    }

    public void executeRedo() {
        if (!redoList.isEmpty()) {
            AppAction action = redoList.pop();
            action.execute();
            undoList.push(action);
        }
    }

    public boolean isEnableUndo() {
        return !undoList.isEmpty();
    }

    public boolean isEnableRedo() {
        return !redoList.isEmpty();
    }

    public void add(AppAction action) {
        if (action != null) {
            undoList.push(action);
            redoList.clear();
        }
    }
}
