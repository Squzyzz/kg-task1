module ru.vsu.cs.task1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.vsu.cs.task1 to javafx.fxml;
    exports ru.vsu.cs.task1;
}