module edu.masanz.da.prog.oxo.oxofx {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.masanz.da.prog.oso.fx to javafx.fxml;
    exports edu.masanz.da.prog.oso.fx;
    exports edu.masanz.da.prog.oso.term;
    opens edu.masanz.da.prog.oso.term to javafx.fxml;
    exports edu.masanz.da.prog.oso.model;
    opens edu.masanz.da.prog.oso.model to javafx.fxml;
}