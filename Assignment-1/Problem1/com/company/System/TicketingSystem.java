package com.company.System;

import com.company.Display.Display;
import com.company.Microcontroller.Microcontroller;
import com.company.Payment_Terminal;
import com.company.Storage.Storage;
import com.company.Ticket.Ticketing;

public class TicketingSystem {
     Display display;
    Microcontroller microcontroller;
    Storage storage;
     Ticketing ticketing;
     Payment_Terminal pt;

    public TicketingSystem(Display display, Microcontroller microcontroller, Storage storage, Ticketing ticketing, Payment_Terminal pt) {
        this.display = display;
        this.microcontroller = microcontroller;
        this.storage = storage;
        this.ticketing = ticketing;
        this.pt = pt;
    }

    public void printComponent() {
        microcontroller.added();
        display.display();
        ticketing.ticket();
        storage.storage();
        pt.Payment();
    }
}
