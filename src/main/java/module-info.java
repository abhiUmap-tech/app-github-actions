module com.advance.java.concepts.testgithubactions {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.advance.java.concepts.testgithubactions to javafx.fxml;
    exports com.advance.java.concepts.testgithubactions;
}