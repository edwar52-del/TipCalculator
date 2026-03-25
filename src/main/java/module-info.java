module aydin.tip_calculator_1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens aydin.tip_calculator_1 to javafx.fxml;
    exports aydin.tip_calculator_1;
}