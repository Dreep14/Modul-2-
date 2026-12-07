package org.example.view.menu;

import lombok.AllArgsConstructor;
import org.example.controller.Controller;
import org.example.controller.action.AppAction;

import javax.swing.*;

@AllArgsConstructor
public class SwitchAction implements AppCommand {

    private Controller controller;
    private AppAction action;
    private JRadioButtonMenuItem radioButton;


    public void execute() {
        controller.switchAction(action);
        radioButton.setSelected(true);
    }
}