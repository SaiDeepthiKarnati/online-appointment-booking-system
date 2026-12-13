package com.appointment;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/appointments")
public class AppointmentServlet extends HttpServlet {

    private AppointmentDAO dao = new AppointmentDAO();

    // Handle GET Requests
    @Override
    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if ("cancel".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                boolean cancelled = dao.cancelAppointment(id);

                request.setAttribute("message",cancelled ? "Appointment cancelled successfully!": "Appointment not found or already cancelled!");

                request.setAttribute("appointments",dao.getAllAppointments());

            } else if ("search".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                Appointment appointment = dao.getAppointmentById(id);

                request.setAttribute("searchResult", appointment);

            } else {

                List<Appointment> list = dao.getAllAppointments();

                request.setAttribute("appointments", list);
            }

            request.getRequestDispatcher("appointments.jsp").forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid appointment ID!");

        } catch (SQLException e) {

            throw new ServletException("Database error", e);
        }
    }

    // Handle POST Requests
    @Override
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

        try {

            String name = request.getParameter("customerName");
            String phone = request.getParameter("phone");
            String service = request.getParameter("serviceName");
            String date = request.getParameter("appointmentDate");
            String time = request.getParameter("appointmentTime");

            if (name == null || name.trim().isEmpty()
                    || phone == null || !phone.matches("[0-9]{10}")
                    || service == null || service.trim().isEmpty()
                    || date == null || time == null
                    || date.isEmpty() || time.isEmpty()) {

                request.setAttribute("message","Please enter valid appointment details!");

                request.getRequestDispatcher("index.jsp").forward(request, response);

                return;
            }

            LocalDate selectedDate = LocalDate.parse(date);

            if (selectedDate.isBefore(LocalDate.now())) {

                request.setAttribute("message", "Past dates are not allowed!");

                request.getRequestDispatcher("index.jsp") .forward(request, response);

                return;
            }

            Appointment appointment = new Appointment( name.trim(),phone,service, date, time + ":00"
            );

            boolean booked = dao.bookAppointment(appointment);

            if (booked) {

                response.sendRedirect("appointments?message=success");

            } else {

                request.setAttribute("message", "This time slot is already booked!");

                request.getRequestDispatcher("index.jsp").forward(request, response);
            }

        } catch (IllegalArgumentException e) {

            request.setAttribute("message", "Invalid date or time!");

            request.getRequestDispatcher("index.jsp") .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException("Database error", e);
        }
    }
}
