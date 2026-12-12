package cl.duoc.ecocamping;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import cl.duoc.ecocamping.dao.ArriendoDAOBD;
import cl.duoc.ecocamping.repository.ArriendoRepository;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("hello-view.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1000, 650);

        // CONECTAMOS EL CONTROLADOR CON EL REPOSITORY
        HelloController controller = fxmlLoader.getController();

        controller.setRepository(
                new ArriendoRepository(new ArriendoDAOBD()));

        stage.setTitle("EcoCamping - Gestion de Arriendos");
        stage.setScene(scene);
        stage.show();
    }
}