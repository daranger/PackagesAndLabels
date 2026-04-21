package uz.aut.PackagesAndLabels.controller;

import uz.aut.PackagesAndLabels.dto.OuterClass;
import javafx.scene.layout.VBox;

public class UiController {
    private final OuterClass.InnerConfig config = new OuterClass.InnerConfig();

    /**
     * 1. AWT Version
     */
    public void setupAwt(java.awt.Panel panel) {
        java.awt.TextField in1 = new java.awt.TextField("5", 5);
        java.awt.TextField in2 = new java.awt.TextField("3", 5);
        java.awt.Button btn = new java.awt.Button(config.getButtonText());
        java.awt.Label res = new java.awt.Label("Result: ");

        btn.addActionListener(e -> {
            res.setText("Result: " + config.calculateSum(in1.getText(), in2.getText()));
        });

        panel.add(in1);
        panel.add(in2);
        panel.add(btn);
        panel.add(res);
    }

    /**
     * 2. Swing Version
     */
    public void setupSwing(javax.swing.JPanel panel) {
        javax.swing.JTextField in1 = new javax.swing.JTextField("5", 5);
        javax.swing.JTextField in2 = new javax.swing.JTextField("3", 5);
        javax.swing.JButton btn = new javax.swing.JButton(config.getButtonText());
        javax.swing.JLabel res = new javax.swing.JLabel("Result: ");

        btn.addActionListener(e -> {
            res.setText("Result: " + config.calculateSum(in1.getText(), in2.getText()));
        });

        panel.add(in1);
        panel.add(in2);
        panel.add(btn);
        panel.add(res);
    }

    /**
     * 3. JavaFX Version
     */
    public void setupJavaFx(VBox root) {
        javafx.scene.control.TextField in1 = new javafx.scene.control.TextField("5");
        javafx.scene.control.TextField in2 = new javafx.scene.control.TextField("3");
        javafx.scene.control.Button btn = new javafx.scene.control.Button(config.getButtonText());
        javafx.scene.control.Label res = new javafx.scene.control.Label("Result: ");

        btn.setOnAction(e -> {
            res.setText("Result: " + config.calculateSum(in1.getText(), in2.getText()));
        });

        root.getChildren().addAll(in1, in2, btn, res);
    }
}