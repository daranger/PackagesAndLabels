package uz.aut.PackagesAndLabels;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import uz.aut.PackagesAndLabels.controller.UiController;
import javax.swing.SwingUtilities;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        UiController controller = new UiController();

        // JavaFX
        VBox root = new VBox(10);
        controller.setupJavaFx(root);
        primaryStage.setTitle("JavaFX Calc");
        primaryStage.setScene(new Scene(root, 200, 200));
        primaryStage.show();

        // Swing
        SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame f = new javax.swing.JFrame("Swing Calc");
            javax.swing.JPanel p = new javax.swing.JPanel();
            controller.setupSwing(p);
            f.add(p);
            f.setSize(200, 200);
            f.setLocation((int) (primaryStage.getX() + 220), (int) primaryStage.getY());
            f.setVisible(true);
        });

        // AWT
        SwingUtilities.invokeLater(() -> {
            java.awt.Frame f = new java.awt.Frame("AWT Calc");
            java.awt.Panel p = new java.awt.Panel();
            controller.setupAwt(p);
            f.add(p);
            f.setSize(200, 200);
            f.setLocation((int) primaryStage.getX(), (int) (primaryStage.getY() + 250));
            f.setVisible(true);
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}