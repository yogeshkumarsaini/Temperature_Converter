module com.example.temp_convertor {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires jfxrt;
    requires rt;

    opens com.internshala.javafx to javafx.graphics;
    exports com.internshala.javafx;
}