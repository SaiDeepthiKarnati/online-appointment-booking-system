package com.appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // Book Appointment
    public boolean bookAppointment(Appointment appointment)
            throws SQLException {

        String checkSql = "SELECT COUNT(*) FROM appointments " + "WHERE appointment_date=? " + "AND appointment_time=? AND status='BOOKED'";

        String insertSql = "INSERT INTO appointments " + "(customer_name, phone, service_name, " + "appointment_date, appointment_time) " + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Prevent two bookings for the same slot
            try (PreparedStatement check = con.prepareStatement(checkSql)) {

                check.setDate(1, Date.valueOf(appointment.getAppointmentDate()));

                check.setTime(2, Time.valueOf(appointment.getAppointmentTime()));

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next() && rs.getInt(1) > 0) {
                        return false;
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                ps.setString(1, appointment.getCustomerName());
                ps.setString(2, appointment.getPhone());
                ps.setString(3, appointment.getServiceName());

                ps.setDate(4, Date.valueOf(appointment.getAppointmentDate()));

                ps.setTime(5, Time.valueOf(appointment.getAppointmentTime()));

                return ps.executeUpdate() > 0;
            }
        }
    }

    // View All Appointments
    public List<Appointment> getAllAppointments()throws SQLException {

        List<Appointment> list = new ArrayList<>();

        String sql = "SELECT * FROM appointments ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapAppointment(rs));
            }
        }

        return list;
    }

    // Search Appointment By ID
    public Appointment getAppointmentById(int id)throws SQLException {

        String sql = "SELECT * FROM appointments WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapAppointment(rs);
                }
            }
        }

        return null;
    }

    // Cancel Appointment
    public boolean cancelAppointment(int id)throws SQLException {

        String sql = "UPDATE appointments SET status='CANCELLED' " + "WHERE id=? AND status='BOOKED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert ResultSet into Appointment Object
    private Appointment mapAppointment(ResultSet rs)throws SQLException {

        return new Appointment(
                rs.getInt("id"),
                rs.getString("customer_name"),
                rs.getString("phone"),
                rs.getString("service_name"),
                rs.getDate("appointment_date").toString(),
                rs.getTime("appointment_time").toString(),
                rs.getString("status")
        );
    }
}
