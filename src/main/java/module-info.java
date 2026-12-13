module com.juliao.sig_biblioteca {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.juliao.sig_biblioteca to javafx.fxml;
    exports com.juliao.sig_biblioteca;
}