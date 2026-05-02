package com.example.App;

import com.example.dao.TicketDAO;
import com.example.entity.Ticket;

import java.util.Date;

public class App {
    public static void main(String[] args) {

        TicketDAO dao = new TicketDAO();

        Ticket ticket = new Ticket(
                "Login Issue",
                new Date(),
                "Open",
                "High",
                "User unable to login"
        );

        dao.saveTicket(ticket);
    }
}