<%@ page import="java.util.List" %>
<%@ page import="com.appointment.Appointment" %>

<!DOCTYPE html>
<html>
<head>
    <title>Appointment Details</title>

    <style>
        body {
            font-family: Arial;
            padding: 25px;
            background: #f2f4f7;
        }

        table {
            width: 100%;
            background: white;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }

        th {
            background: #2874a6;
            color: white;
        }

        a {
            text-decoration: none;
            color: #2874a6;
        }

        .message {
            color: green;
        }
    </style>
</head>

<body>

<h2>Appointment Details</h2>

<%
    String message = (String) request.getAttribute("message");

    if (message != null) {
%>
    <p class="message"><%= message %></p>
<%
    }

    String queryMessage = request.getParameter("message");

    if ("success".equals(queryMessage)) {
%>
    <p class="message">Appointment booked successfully!</p>
<%
    }
%>

<h3>Search Appointment</h3>

<form action="appointments" method="get">
    <input type="hidden" name="action" value="search">

    <input type="number" name="id"
           placeholder="Enter Appointment ID" min="1" required>

    <button type="submit">Search</button>
</form>

<%
    Appointment searchResult =
        (Appointment) request.getAttribute("searchResult");

    if (request.getAttribute("searchResult") != null) {
%>
    <h3>Search Result</h3>

    <p>ID: <%= searchResult.getId() %></p>
    <p>Name: <%= searchResult.getCustomerName() %></p>
    <p>Phone: <%= searchResult.getPhone() %></p>
    <p>Service: <%= searchResult.getServiceName() %></p>
    <p>Date: <%= searchResult.getAppointmentDate() %></p>
    <p>Time: <%= searchResult.getAppointmentTime() %></p>
    <p>Status: <%= searchResult.getStatus() %></p>

<%
    } else if ("search".equals(request.getParameter("action"))) {
%>
    <p>No appointment found!</p>
<%
    }
%>

<h3>All Appointments</h3>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Phone</th>
        <th>Service</th>
        <th>Date</th>
        <th>Time</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

<%
    List<Appointment> appointments =
        (List<Appointment>) request.getAttribute("appointments");

    if (appointments != null) {

        for (Appointment a : appointments) {
%>

    <tr>
        <td><%= a.getId() %></td>
        <td><%= a.getCustomerName() %></td>
        <td><%= a.getPhone() %></td>
        <td><%= a.getServiceName() %></td>
        <td><%= a.getAppointmentDate() %></td>
        <td><%= a.getAppointmentTime() %></td>
        <td><%= a.getStatus() %></td>

        <td>
            <% if ("BOOKED".equals(a.getStatus())) { %>
                <a href="appointments?action=cancel&id=<%= a.getId() %>"
                   onclick="return confirm('Cancel this appointment?')">
                    Cancel
                </a>
            <% } else { %>
                Cancelled
            <% } %>
        </td>
    </tr>

<%
        }
    }
%>

</table>

<br>

<a href="index.jsp">Book New Appointment</a>

</body>
</html>
