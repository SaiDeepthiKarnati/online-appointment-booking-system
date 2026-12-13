<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Online Appointment Booking</title>

    <style>
        body {
            font-family: Arial;
            background: #f2f4f7;
            padding: 30px;
        }

        .container {
            width: 400px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        input, select, button {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            box-sizing: border-box;
        }

        button {
            background: #2874a6;
            color: white;
            border: none;
            cursor: pointer;
        }

        .message {
            color: #c0392b;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Book Your Appointment</h2>

    <%
        String message = (String) request.getAttribute("message");

        if (message != null) {
    %>
        <p class="message"><%= message %></p>
    <%
        }
    %>

    <form action="appointments" method="post">

        <label>Customer Name</label>
        <input type="text" name="customerName" required>

        <label>Phone Number</label>
        <input type="tel" name="phone"
               pattern="[0-9]{10}" maxlength="10" required>

        <label>Select Service</label>
        <select name="serviceName" required>
            <option value="">Choose Service</option>
            <option value="General Consultation">
                General Consultation
            </option>
            <option value="Dental Checkup">
                Dental Checkup
            </option>
            <option value="Eye Checkup">
                Eye Checkup
            </option>
            <option value="Other Service">
                Other Service
            </option>
        </select>

        <label>Appointment Date</label>
        <input type="date" name="appointmentDate" required>

        <label>Appointment Time</label>
        <input type="time" name="appointmentTime" required>

        <button type="submit">Book Appointment</button>

    </form>

    <p>
        <a href="appointments">View All Appointments</a>
    </p>

</div>

</body>
</html>
