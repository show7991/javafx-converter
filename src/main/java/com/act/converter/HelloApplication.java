package com.act.converter;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

       /*
       - project
       * build temperature converter
       - main features
       * head title(temperature convertor app)
       * an option what temp the user want to enter
       * textfield for user to enter the temp to convert
       * an option of the temp user want to convert to
       * textfield to show the converted temp
       * convert button
       - solution
       * i will use label and text field to display and accept information, button for convert (maybe i will use gridpanel)
       * event handlet to show the converted temp. also the algorithm of the conversion will be here
       * */

        // creating the elements
        GridPane gridpane = new GridPane();
        Label inputLabel = new Label("From");
        ComboBox<String> fromUnit = new ComboBox<>();
        TextField temperatureInput = new TextField();
        Label outputLabel = new Label("To");
        ComboBox<String> toUnit = new ComboBox<>();
        TextField temperatureOutput = new TextField();
        Button convertButton = new Button("Convert");

        // collecting the elements in GridPane
        GridPane.setConstraints(inputLabel, 0, 1);
        GridPane.setConstraints(fromUnit, 0, 2);
        GridPane.setConstraints(temperatureInput, 0, 3);
        GridPane.setConstraints(outputLabel, 2, 1);
        GridPane.setConstraints(toUnit, 2, 2);
        GridPane.setConstraints(temperatureOutput, 2, 3);
        GridPane.setConstraints(convertButton, 1, 5);

        // giving character for the elements
        fromUnit.getItems().addAll("Celsius", "Fahrenheit", "Kelvin");
        fromUnit.setValue("Celsius");
        toUnit.getItems().addAll("Celsius", "Fahrenheit", "Kelvin");
        toUnit.setValue("Fahrenheit");
        temperatureOutput.setEditable(false);
        temperatureInput.setPromptText("Enter Temperature");
        temperatureInput.setPrefWidth(150);
        temperatureOutput.setPromptText("Temperature");
        temperatureOutput.setPrefWidth(150);

        // structuring gridpane
        gridpane.getChildren().addAll( inputLabel, fromUnit,
                temperatureInput, outputLabel, toUnit, temperatureOutput, convertButton);
        gridpane.setHgap(10);
        gridpane.setVgap(10);
        gridpane.setPadding(new Insets(20,20,20,20));

        // connect button
        convertButton.setOnAction(event -> {
            double value = Double.parseDouble(temperatureInput.getText());
            String from = fromUnit.getValue();
            String to = toUnit.getValue();
            double result = convertTemperature(value, from, to);

            temperatureOutput.setText(String.format("%.2f", result));
        });

        // initializing
        Scene scene = new Scene(gridpane, 450, 250);
        stage.setResizable(false);
        stage.setTitle("Temperature Converter Application");
        stage.setScene(scene);
        stage.show();

    }

    private double convertTemperature(double value, String from, String to)
    {
        double Celsius;

        switch (from){
            case "Celsius" :
                Celsius = value ;
                break;
            case "Fahrenheit" :
                Celsius = (value - 32) * 5 / 9;
                break;
            case "Kelvin" :
                Celsius = value - 273.15;
                break;
            default :
                throw new IllegalArgumentException("Invalid input");
        }

        switch (to){
            case "Celsius" :
                 return Celsius;
            case "Fahrenheit":
                return Celsius * 9/5 + 32;
            case "Kelvin":
                return Celsius + 273.15;
            default:
                throw new IllegalArgumentException("Invalid input");

        }
    }

}