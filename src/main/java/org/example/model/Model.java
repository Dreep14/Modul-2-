package org.example.model;

import lombok.Setter;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Model extends Observable {

    @Setter
    private MyShape drawableShape;
    @Setter
    private List<MyShape> shapeList;
    private Model shape;

    public Model() {
        this.shapeList = new ArrayList<>();
    }

    public void addShape(MyShape shape) {
        if (shape != null && !shapeList.contains(shape)) {
            drawableShape = shape;
            shapeList.add(shape);
            setChanged();
            notifyObservers();
        }
    }
    public void setMyShape(MyShape myShape) {
        this.drawableShape = myShape;
    }

    public void changeShape(Point2D x, Point2D y) {
        drawableShape.setFrame(x, y);
        this.setChanged();
        this.notifyObservers();
    }

    public MyShape findShape(Point point) {
        for (MyShape currentShape : shapeList){
            if (currentShape != null && currentShape.contains(point)){
                return currentShape;
            }
        }
        return null;
    }

    public void moveShape(MyShape shape, double dx, double dy) {
        shape.translate(dx, dy);
        this.setChanged();
        this.notifyObservers();
    }

    public void draw(Graphics2D g) {
        for (MyShape shape : shapeList) {
            if (shape != null) {
                shape.draw(g);
            }
        }
    }

    public void refresh(){
        setChanged();
        notifyObservers();
    }

    public void removeShape(MyShape shape){
        if (shapeList.remove(shape)){
            setChanged();
            notifyObservers();
        }
    }

}
