package org.example.employee_leave_management_system;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class HelloController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<String> leaveTypeBox;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TableView<LeaveRequest> table;

    @FXML
    private TableColumn<LeaveRequest, String> employeeColumn;

    @FXML
    private TableColumn<LeaveRequest, String> typeColumn;

    @FXML
    private TableColumn<LeaveRequest, LocalDate> startColumn;

    @FXML
    private TableColumn<LeaveRequest, LocalDate> endColumn;

    @FXML
    private TableColumn<LeaveRequest, String> daysColumn;

    private final ObservableList<LeaveRequest> requests = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        leaveTypeBox.getItems().addAll("Vacation", "Sick Leave", "Unpaid Leave");

        employeeColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getEmployee())
        );
        typeColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getLeaveType())
        );
        startColumn.setCellValueFactory(
                data -> new SimpleObjectProperty<>(data.getValue().getStartDate())
        );
        endColumn.setCellValueFactory(
                data -> new SimpleObjectProperty<>(data.getValue().getEndDate())
        );
        daysColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getTotalDays())
        );

        table.setItems(requests);
    }

    @FXML
    private void onApplyLeave() {
        String name = nameField.getText().trim();
        String type = leaveTypeBox.getValue();
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();

        if (name.isEmpty() || type == null || start == null || end == null) {
            return;
        }

        requests.add(new LeaveRequest(name, type, start, end));

        nameField.clear();
        leaveTypeBox.getSelectionModel().clearSelection();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
    }

    @FXML
    private void onDelete() {
        LeaveRequest selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            requests.remove(selected);
        }
    }
}