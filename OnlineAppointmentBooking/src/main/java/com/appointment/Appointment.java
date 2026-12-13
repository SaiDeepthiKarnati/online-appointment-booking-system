package com.appointment;

public class Appointment {

    private int id;
    private String customerName;
    private String phone;
    private String serviceName;
    private String appointmentDate;
    private String appointmentTime;
    private String status;

    public Appointment(int id, String customerName, String phone, String serviceName, String appointmentDate, String appointmentTime, String status) {

        this.id = id;
        this.customerName = customerName;
        this.phone = phone;
        this.serviceName = serviceName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
    }

    public Appointment(String customerName, String phone, String serviceName, String appointmentDate, String appointmentTime) {

        this(0, customerName, phone, serviceName, appointmentDate, appointmentTime, "BOOKED");
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getStatus() {
        return status;
    }
}
