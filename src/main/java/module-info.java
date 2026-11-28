
module com.example.simulating_operations_of_a_dairy_firm {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.example.simulating_operations_of_a_dairy_firm;

    exports com.example.simulating_operations_of_a_dairy_firm
            to javafx.graphics, javafx.fxml;

    exports com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;
    exports com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer;
    exports com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer;
    exports com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model;
    exports com.example.simulating_operations_of_a_dairy_firm.util;

    opens com.example.simulating_operations_of_a_dairy_firm
            to javafx.fxml;

    opens com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir
            to javafx.fxml;
    opens com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.dairy_farmer
            to javafx.fxml;
    opens com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.milk_collection_officer
            to javafx.fxml;
    opens com.example.simulating_operations_of_a_dairy_firm.mst_sharia_khoda_jui_2312675.model
            to javafx.fxml;
    opens com.example.simulating_operations_of_a_dairy_firm.util
            to javafx.fxml;
}
