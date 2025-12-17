package org.example.employee_leave_management_system;

import javafx.beans.property.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LeaveRequest {

    private final StringProperty employee = new SimpleStringProperty();
    private final StringProperty leaveType = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> startDate = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDate> endDate = new SimpleObjectProperty<>();
    private final StringProperty totalDays = new SimpleStringProperty();

    public LeaveRequest(String employee, String leaveType, LocalDate startDate, LocalDate endDate) {
        this.employee.set(employee);
        this.leaveType.set(leaveType);
        this.startDate.set(startDate);
        this.endDate.set(endDate);

        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        totalDays.set(days + " days");
    }

    public String getEmployee() {
        return employee.get();
    }

    public String getLeaveType() {
        return leaveType.get();
    }

    public LocalDate getStartDate() {
        return startDate.get();
    }

    public LocalDate getEndDate() {
        return endDate.get();
    }

    public String getTotalDays() {
        return totalDays.get();
    }
}