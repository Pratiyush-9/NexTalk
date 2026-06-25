module com.nextalk.nextalk {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires jbcrypt;

    opens com.nextalk.nextalk to javafx.fxml;
    opens com.nextalk.nextalk.controller to javafx.fxml;
    exports com.nextalk.nextalk;
}