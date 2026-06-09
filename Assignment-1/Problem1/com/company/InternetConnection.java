package com.company;

public class InternetConnection {
    private String connection;
    String  connectionType;

    public InternetConnection(int choiceType) {


        //this.framework = framework;
        switch(choiceType){
            case 1:
                //System.out.println("System is connected with Wifi");
                connectionType="Wifi";
                break;
            case 2:
                //System.out.println("System is connected with Ethernet");
                connectionType="Ethernet";
                break;
            case 3:
                //System.out.println("System is connected with SIM card");
                connectionType="SIM card";
                break;
            default:
                throw new IllegalArgumentException("Invalid type");
        }

    }

    public void connection() {
        System.out.println("System is connected with "+ connectionType + ".");
    }
}
