package FinalProject;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class MineSweeper extends Application {
	@Override
	public void start(Stage	primaryStage) {
		
		GameBoard gameBoard = new GameBoard();
		GameController gameController = new GameController(gameBoard);
		GridPane gridPane = gameController.getGridPane();

		BorderPane pane = new BorderPane();
		pane.setCenter(gridPane);

		Scene scene = new Scene(pane, 500, 250);
		primaryStage.setTitle("MineSweeper");
		primaryStage.setScene(scene);
		primaryStage.show();
	}
}
