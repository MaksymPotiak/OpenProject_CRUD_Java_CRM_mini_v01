module com.example.creactjavafx {
    requires javafx.controls;
    requires javafx.fxml;
            
            requires com.dlsc.formsfx;
    requires java.sql;

    opens com.example.creactjavafx to javafx.fxml;
    exports com.example.creactjavafx;
}