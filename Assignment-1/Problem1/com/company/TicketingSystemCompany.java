package com.company;

import com.company.System.SystemBuilder;
import com.company.System.SystemFactory;
import com.company.System.TicketingSystem;

import java.util.Scanner;

public class TicketingSystemCompany {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Choose a package " + "\n"+
                "(1) Basic - [ ATMega32 with LCD display ]\n" +
                "(2) Standard - [ Arduino Mega with LED display ]\n" +
                "(3) Advanced - [ Raspberry Pi with OLED display ]\n" +
                "(4) Premium - [ Raspberry Pi with touch screen display ]\n");
        int  packageType = scanner.nextInt();

//        TicketingSystem ticketingSystem = SystemFactory.newSystem(packageType);
//        ticketingSystem.printEquipment();

        SystemBuilder builder = new SystemBuilder();

        System.out.print("Choose a internet connection type: \n(1) WiFi\n(2) Ethernet (3) SIM card\n ");
        int  connectionType = scanner.nextInt();

        System.out.print("Choose a web server framework:\n(1) Django\n(2) NodeJS\n(3) Ruby\n ");
        int  FrameworkType = scanner.nextInt();

        TicketingSystem ticketingSystem = SystemFactory.newSystem(packageType);
        ticketingSystem.printComponent();
        builder.setConnection(connectionType)
                .setFramework(FrameworkType)
                .showSB();

        scanner.close();
    }
}
