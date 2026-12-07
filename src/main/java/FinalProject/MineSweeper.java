package FinalProject;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;

public class MineSweeper extends Application {
	@Override
	public void start(Stage primaryStage) {
		
		Text text = new Text();
		text.setText("Hello");
		text.setStroke(Color.BLACK);

		BorderPane pane = new BorderPane();
		pane.setCenter(text);

		Scene scene = new Scene(pane, 500, 250);
		primaryStage.setTitle("Hello");
		primaryStage.setScene(scene);
		primaryStage.show();
	}
}
