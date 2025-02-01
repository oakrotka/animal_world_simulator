package agh.ics.oop.presenter;

import agh.ics.oop.Simulation;
import agh.ics.oop.SimulationEngine;
import agh.ics.oop.model.data.Boundary;
import agh.ics.oop.model.data.MoveDirection;
import agh.ics.oop.model.entity.WorldElement;
import agh.ics.oop.model.map.WorldMap;
import agh.ics.oop.model.util.MapChangeListener;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

import java.util.ArrayList;
import java.util.List;


public class SimulationPresenter implements MapChangeListener {
    private static final int CELL_WIDTH = 50;
    private static final int CELL_HEIGHT = 50;
    @FXML
    private Label infoLabel;
    @FXML
    private TextField moveList;
    @FXML
    private Label moveLabel;
    @FXML
    private GridPane mapGrid = new GridPane();

    WorldMap map;

    private final List<Simulation> sims = new ArrayList<>();
    private SimulationEngine engine;

    public void setWorldMap(WorldMap map) {
        this.map = map;
    }

    public void addSimulation(Simulation sim) {
        sims.add(sim);
    }

    public void setMoveList(List<String> directions) {
        this.moveList.setText(directions.toString());
    }

    void drawMap() {
        clearGrid();

        // Setting up the grid
        Boundary bounds = map.getCurrentBounds();
        int columns = bounds.upperRight().getX() - bounds.lowerLeft().getX() + 1;
        for (int i = 0; i <= columns; i++) {
            mapGrid.getColumnConstraints().add(new ColumnConstraints(CELL_WIDTH));
        }
        int rows = bounds.upperRight().getY() - bounds.lowerLeft().getY() + 1;
        for (int i = 0; i <= rows; i++) {
            mapGrid.getRowConstraints().add(new RowConstraints(CELL_HEIGHT));
        }

        // Outline
        Label legend = new Label("y\\x");
        mapGrid.add(legend, 0, 0, 1, 1);
        GridPane.setHalignment(legend, HPos.CENTER);
        for (int x = 0; x < columns; x++) {
            Label label = new Label(Integer.toString(x + bounds.lowerLeft().getX()));
            mapGrid.add(label, x + 1, 0, 1, 1);
            GridPane.setHalignment(label, HPos.CENTER);
        }
        for (int y = 0; y < rows; y++) {
            Label label = new Label(Integer.toString(y + bounds.lowerLeft().getY()));
            mapGrid.add(label, 0, rows - y, 1, 1);
            GridPane.setHalignment(label, HPos.CENTER);
        }

        // Adding WorldElements
        for (WorldElement entity: map.getElements()) {
            if (map.objectAt(entity.getLocation()) != entity) {
                continue;
            }
            Label representation = new Label(entity.toString());
            mapGrid.add(
                    representation,
                    entity.getLocation().getX() - bounds.lowerLeft().getX() + 1,
                    bounds.upperRight().getY() - entity.getLocation().getY() + 1,
                    1, 1
            );
            GridPane.setHalignment(representation, HPos.CENTER);
        }
    }

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        Platform.runLater(() -> {
            drawMap();
            moveLabel.setText(message);
        });
    }

    @FXML
    public void onSimulationStartClicked(ActionEvent actionEvent) {
        this.engine = new SimulationEngine(sims);
        this.engine.runAsyncInThreadPool();
    }

    public void close() {
        if (this.engine != null) {
            this.engine.closeSimulationNow();
        }
    }

    private void clearGrid() {
        mapGrid.getChildren().retainAll(mapGrid.getChildren().getFirst()); // hack to retain visible grid lines
        mapGrid.getColumnConstraints().clear();
        mapGrid.getRowConstraints().clear();
    }
}
