package com.company.System;

import com.company.Display.*;
//import com.company.Microcontroller.ATMega32;
//import com.company.Microcontroller.ArduinoMega;
import com.company.Microcontroller.*;
//import com.company.Microcontroller.RaspberryPi;
import com.company.Payment_Terminal;
import com.company.Storage.*;
//import com.company.Storage.SDCard;
//import com.company.Storage.Storage;
//import com.company.Ticket.NFC;
//import com.company.Ticket.RFID;
import com.company.Ticket.*;

public class SystemFactory {
    public static TicketingSystem newSystem(int packageType) {
        Display display ;
        Microcontroller microcontroller;
        Storage storage;
        Ticketing ticketing ;
        Payment_Terminal paymentTerminal;

        switch (packageType) {
            case 1:
                display = new LCD();
                microcontroller = new ATMega32();
                storage = new SDCard();
                ticketing = new RFID();
                paymentTerminal = new Payment_Terminal();
                break;
            case 2:
                display = new LED();
                microcontroller = new ArduinoMega();
                storage = new SDCard();
                ticketing = new RFID();
                paymentTerminal = new Payment_Terminal();
                break;
            case 3:
                display = new OLED();
                microcontroller = new RaspberryPi();
                storage = new InBuilt();
                ticketing = new NFC();
                paymentTerminal = new Payment_Terminal();
                break;
            case 4:
                display = new TouchScreen();
                microcontroller = new RaspberryPi();
                storage = new InBuilt();
                ticketing = new NFC();
                paymentTerminal = new Payment_Terminal();
                break;
            default:
                throw new IllegalArgumentException("Invalid package type");
        }

        return new TicketingSystem(display, microcontroller, storage, ticketing, paymentTerminal );
    }
}

