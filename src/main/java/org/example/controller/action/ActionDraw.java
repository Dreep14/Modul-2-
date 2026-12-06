package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;
import org.example.model.factory.ShapeFactory;
import org.example.model.factory.ShapeState;

import java.awt.*;

public class ActionDraw implements AppAction {

    private final Model model;
    private final ShapeFactory shapeFactory;
    private final ShapeState shapeState;

    private Point firstPoint;
    private MyShape lastShape;

    private boolean finished;
    private boolean command;

    public ActionDraw(Model model, ShapeState shapeState) {
        this.model = model;
        this.shapeState = shapeState;
        this.shapeFactory = ShapeFactory.getInstance();
    }

    private ActionDraw(Model model, MyShape shape) {
        this.model = model;
        this.shapeState = null;
        this.shapeFactory = null;
        this.lastShape = shape;
        this.command = true;
    }

    @Override
    public void mousePressed(Point point) {
        if (command) return;

        firstPoint = point;
        lastShape = shapeFactory.createShape(shapeState);
        model.addShape(lastShape);
        finished = false;
    }

    @Override
    public void mouseDragged(Point point) {
        if (command || lastShape == null) return;

        lastShape.setFrame(firstPoint, point);
        model.refresh();
    }

    @Override
    public void mouseReleased(Point point) {
        if (!command && lastShape != null) {
            lastShape.setFrame(firstPoint, point);
            model.refresh();
            finished = true;
        }
    }

    @Override
    public void execute() {
        if (command) {
            model.addShape(lastShape);
        }
    }

    @Override
    public void unexecute() {
        if (command) {
            model.removeShape(lastShape);
        }
    }

    @Override
    public AppAction cloneAction() {
        if (command || !finished || lastShape == null) {
            return null;
        }

        AppAction result = new ActionDraw(model, lastShape);
        finished = false;
        return result;
    }
}
