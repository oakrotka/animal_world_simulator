package agh.ics.oop;

import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.data.Vector2d;
import agh.ics.oop.model.map.AbstractWorldMap;
import agh.ics.oop.model.map.GrassField;
import agh.ics.oop.model.map.RectangularMap;
import agh.ics.oop.model.map.WorldMap;
import agh.ics.oop.model.util.ConsoleMapDisplay;
import agh.ics.oop.model.util.OptionsParser;
import agh.ics.oop.presenter.SimulationPresenter;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class SimulationApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getClassLoader().getResource("simulation.fxml"));

        BorderPane viewRoot;
        try {
            viewRoot = loader.load();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return;
        }

        SimulationPresenter presenter = loader.getController();
        configureStage(primaryStage, viewRoot);

        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));
        List<MoveDirection> directions;

        String[] input = getParameters().getRaw().toArray(new String[0]);
        directions = OptionsParser.parseOptions(input);

        AbstractWorldMap map = new GrassField(4);
        presenter.setWorldMap(map);
        presenter.setMoveList(Arrays.stream(input).toList());
        map.registerChangeObserver(presenter);

        Simulation simulation = new Simulation(positions, directions, map);
        presenter.addSimulation(simulation);

        primaryStage.show();
        primaryStage.setOnCloseRequest(event -> presenter.close());
    }

    private void configureStage(Stage primaryStage, BorderPane viewRoot) {
        Scene scene = new Scene(viewRoot);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Simulation app");
        primaryStage.minWidthProperty().bind(viewRoot.minWidthProperty());
        primaryStage.minHeightProperty().bind(viewRoot.minHeightProperty());
    }
}
