package pe.edu.upeu.ventasropa.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.util.Map;

@Controller
public class MainController {

    @FXML private BorderPane bp;
    @FXML private MenuBar menuBar;
    @FXML private TabPane tabPane;
    @FXML private MenuItem menuProductos, menuClientes, menuVentas, menuSalir;

    @Autowired
    ApplicationContext context;

    @FXML
    public void initialize() {
        MenuItemListener mIL = new MenuItemListener();
        menuProductos.setOnAction(mIL::handle);
        menuClientes.setOnAction(mIL::handle);
        menuVentas.setOnAction(mIL::handle);
        menuSalir.setOnAction(mIL::handle);
    }

    class MenuItemListener {
        Map<String, String[]> menuConfig = Map.of(
                "menuProductos", new String[]{"/fxml/producto.fxml", "Gestión de Productos", "T"},
                "menuClientes", new String[]{"/fxml/cliente.fxml", "Gestión de Clientes", "T"},
                "menuVentas", new String[]{"/fxml/venta.fxml", "Punto de Venta", "T"},
                "menuSalir", new String[]{"", "Salir", "C"}
        );

        public void handle(ActionEvent e) {
            String id = ((MenuItem) e.getSource()).getId();
            if (menuConfig.containsKey(id)) {
                String[] items = menuConfig.get(id);
                if (items[2].equals("C")) {
                    Platform.exit();
                    System.exit(0);
                } else {
                    abrirTabPaneFXML(items[0], items[1]);
                }
            }
        }

        private void abrirTabPaneFXML(String fxmlPath, String title) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
                fxmlLoader.setControllerFactory(context::getBean);
                Parent root = fxmlLoader.load();

                ScrollPane scrollPane = new ScrollPane(root);
                scrollPane.setFitToWidth(true);
                scrollPane.setFitToHeight(true);

                Tab newTab = new Tab(title, scrollPane);
                tabPane.getTabs().clear();
                tabPane.getTabs().add(newTab);

            } catch (IOException ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Error al cargar la vista");
                alert.setContentText("No se pudo cargar: " + fxmlPath);
                alert.showAndWait();
            }
        }
    }
}