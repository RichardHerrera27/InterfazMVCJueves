module com.mycompany.vistamvc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.vistamvc.controller.interfaz to javafx.fxml;
    exports com.mycompany.vistamvc;
    exports com.mycompany.vistamvc.controller.interfaz;
}
