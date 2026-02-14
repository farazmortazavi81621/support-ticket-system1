package edu.ticket;
import edu.ticket.core.*;
import edu.ticket.factory.*;
import edu.ticket.observer.*;

public class Main {
    public static void main(String[] args) {
        TicketFactory webFactory = new WebTicketFactory();
        TicketFactory emailFactory = new EmailTicketFactory();

        Ticket t1 = webFactory.createTicket("Login Bug", "BUG");
        Ticket t2 = emailFactory.createTicket("Reset password?", "QUESTION");

        TicketService service = new TicketService();
        service.addObserver(new Logger());

        service.handleTicket(t1);
        service.handleTicket(t2);
    }
}
