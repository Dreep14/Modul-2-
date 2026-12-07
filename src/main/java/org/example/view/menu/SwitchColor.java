package org.example.view.menu;


import lombok.AllArgsConstructor;
import org.example.model.factory.ShapeState;

import javax.swing.*;
import java.awt.*;

@AllArgsConstructor
public class SwitchColor implements AppCommand {
    private ShapeState shapeState;
    private boolean useDefault;
    private Color defaultColor;
    private JRadioButtonMenuItem radioButton;


    @Override
    public void execute() {
        if (useDefault) {
            shapeState.setColor(defaultColor);
            radioButton.setSelected(true);
            return;
        }

        Color selectedColor = JColorChooser.showDialog(null, "Выбор цвета", shapeState.getColor());
        if (selectedColor != null) {
            shapeState.setColor(selectedColor);
            radioButton.setSelected(true);
        }
    }
}
