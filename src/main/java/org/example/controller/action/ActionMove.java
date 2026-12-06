package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;

public class ActionMove implements AppAction {

    private final Model model;

    private MyShape movingShape;
    private Point lastPoint;

    private double totalDx;
    private double totalDy;

    private boolean command;

    public ActionMove(Model model) {
        this.model = model;
    }

    // Конструктор сохранённого действия перемещения
    private ActionMove(Model model, MyShape shape,
                       double dx, double dy) {
        this.model = model;
        this.movingShape = shape;
        this.totalDx = dx;
        this.totalDy = dy;
        this.command = true;
    }

    @Override
    public void mousePressed(Point point) {
        if (command) return;

        movingShape = model.findShape(point);
        lastPoint = point;

        totalDx = 0;
        totalDy = 0;
    }

    @Override
    public void mouseDragged(Point point) {
        if (command || movingShape == null || lastPoint == null) {
            return;
        }

        double dx = point.getX() - lastPoint.getX();
        double dy = point.getY() - lastPoint.getY();

        model.moveShape(movingShape, dx, dy);

        totalDx += dx;
        totalDy += dy;

        lastPoint = point;
    }

    @Override
    public void mouseReleased(Point point) {
        // Перемещение фиксируется в cloneAction()
    }

    @Override
    public void execute() {
        if (command) {
            model.moveShape(movingShape, totalDx, totalDy);
        }
    }

    @Override
    public void unexecute() {
        if (command) {
            model.moveShape(movingShape, -totalDx, -totalDy);
        }
    }

    @Override
    public AppAction cloneAction() {
        if (command || movingShape == null ||
                (totalDx == 0 && totalDy == 0)) {
            return null;
        }

        AppAction result = new ActionMove(
                model, movingShape, totalDx, totalDy
        );

        movingShape = null;
        lastPoint = null;
        totalDx = 0;
        totalDy = 0;

        return result;
    }
}