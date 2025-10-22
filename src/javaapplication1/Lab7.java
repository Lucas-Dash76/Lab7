/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//https://github.com/Lucas-Dash76/Lab7
package javaapplication1;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Group;


import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 2389873
 */
public class Lab7 extends Application{


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    launch(args);    
            }


    @Override
    public void start(Stage stage) {
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(25,25,25,25));
        
        Circle object1 = new Circle(0, 0, 10);
        object1.setFill(Color.BLUE);
        Circle object2 = new Circle(125, 125, 25);
        object2.setFill(Color.RED);
        double pointX = 250.0;
        double pointY = 250;
        int time_duration = 3000;
        TranslateTransition n = new TranslateTransition(new Duration(time_duration), object1);
        n.setFromX(0);
        n.setFromY(0);
        n.setToX(pointX);
        n.setToY(0);
        n.setCycleCount(1);
        TranslateTransition p = new TranslateTransition(new Duration(time_duration), object1);
        
        p.setToY(pointY);
        p.setToX(pointX);
        p.setCycleCount(1);
        TranslateTransition q = new TranslateTransition(new Duration(time_duration), object1);
        
        q.setToX(0);
        q.setCycleCount(1);
        TranslateTransition m = new TranslateTransition(new Duration(time_duration), object1);
        
        m.setToY(0);
        m.setCycleCount(1);
        
        SequentialTransition seq = new SequentialTransition(n,p,q,m);
        
        
        Pane pane = new Pane();
        pane.getChildren().add(object1);
        bp.setTop(pane);
        
        FadeTransition fade = new FadeTransition(new Duration(time_duration), object2);
        fade.setFromValue(1);
        fade.setToValue(0.25);
        
        ScaleTransition scale = new ScaleTransition(new Duration(time_duration), object2);
        scale.setFromX(1.0);
        scale.setCycleCount(1);
        scale.setToX(2.0);
        
        
        RotateTransition rotate = new RotateTransition(new Duration(time_duration), object2);
        rotate.setFromAngle(0.0);
        rotate.setToAngle(90.0);
        
        TranslateTransition translate = new TranslateTransition(new Duration(time_duration), object2);
        translate.setFromX(0);
        translate.setFromY(0);
        translate.setToY(-50);
        
        
        SequentialTransition seq2 = new SequentialTransition(fade, scale, rotate, translate);
        
        pane.getChildren().add(object2);
        
        
        Button btn1 = new Button("Start");
        Button btn2 = new Button("Reset");
        Button btn3 = new Button("Exit");
        HBox hb = new HBox();
        hb.getChildren().addAll(btn1, btn2, btn3);
        bp.setBottom(hb);
        
        btn1.setOnAction(e -> {
            seq.play();
            seq2.play();
        });
        btn2.setOnAction(e -> {
            seq.stop();
            seq2.stop();
            seq.playFromStart();
            seq2.playFromStart();
        });
        btn3.setOnAction(e -> {
            seq.stop();
            seq2.stop();
        });
        
        
        
        
        
        Scene s = new Scene(bp, 500, 500);
       
        stage.setScene(s);
        stage.show();
    }
    
}
