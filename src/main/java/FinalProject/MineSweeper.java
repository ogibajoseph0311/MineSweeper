package FinalProject;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class MineSweeper extends Application {
	@Override
	public void start(Stage	primaryStage) {
		
		GameBoard gameBoard = new GameBoard();
		GameController gameController = new GameController(gameBoard);
		StackPane stackPane = gameController.getStackPane();

		BorderPane pane = new BorderPane();
		pane.setCenter(stackPane);

		Scene scene = new Scene(pane, 500, 250);
		primaryStage.setTitle("MineSweeper");
		primaryStage.setScene(scene);
		primaryStage.show();

		gameController.setHandler(scene);
	}
}
