package com.example.template;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class HelloController {

    public Button btnClick;
    public Label lblDisplay;
    public TextField txtInput;
    public GridPane gpane;
    private Button[][] btn;
    public Button btn1;
    gameplay g=new gameplay();
    public void red(ActionEvent actionEvent){
        String t=txtInput.getText();
        int one=t.charAt(0);
        int two=t.charAt(2);
        btn[one][two].setStyle("-fx-background-color: #cc4a4a");
        g.getBoard()[one][two].changeColor("#cc4a4a");
    }
    public void updateScreen(){
        tile[][] board=g.getBoard();

    }
    public void handleClick(ActionEvent actionEvent) {
        int x = 20;
        int y = 20;

        btn = new Button[x][y];


        gpane.getChildren().clear();
        gpane.setGridLinesVisible(true);
        for (int i = 0; i < btn.length; i++) {
            for (int j = 0; j < btn[0].length; j++) {
                btn[i][j] = new Button(" ");
                gpane.add(btn[i][j], j, i);
                if((i>=0 && j==0) || (i==0 && j>=0)){
                    g.changeColor(i,j,"gray");
                }
                btn[i][j].setStyle("-fx-background-color: "+g.getBoard()[i][j].getColor());
            }
        }

        // same structure, now for MouseEvent
        EventHandler<MouseEvent> z = new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                System.out.println(event.getSource());
//                gpane.setGridLinesVisible(true);
                Button clicked = (Button) event.getSource();
                int row = GridPane.getRowIndex(clicked);
                int col = GridPane.getColumnIndex(clicked);
                System.out.println("(" + row + "," + col + ")");

                if (event.getButton() == MouseButton.PRIMARY) {
                    System.out.println("LEFT click");
                } else if (event.getButton() == MouseButton.SECONDARY) {
                    System.out.println("RIGHT click");

                }

                blank();
                g.changeColor(row,col,"#1e1e73");
                btn[row][col].setStyle("-fx-background-color: "+g.getBoard()[row][col].getColor());
            }
        };

        for (int i = 0; i < btn.length; i++) {
            for (int j = 0; j < btn[0].length; j++) {
                btn[i][j].setOnMouseClicked(z);   // same pattern as your setOnAction
            }
        }
        //resets the gridlines
        gpane.setGridLinesVisible(false);
        gpane.setGridLinesVisible(true);
    }
    public void blank(){

    }
}