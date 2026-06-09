package com.company;

public class WebServer {
    private String frameworky;
    String framework;
    public WebServer(int  choiceFramework) {
        //this.framework = framework;

        switch(choiceFramework){
            case 1:
                //System.out.println("Webserver is developed with Django");
                framework="Django";
                break;
            case 2:
                //System.out.println("Webserver is developed with NodeJS");
                framework="NodeJS";
                break;
            case 3:
                //System.out.println("Webserver is developed with Ruby");
                framework="Ruby";
                break;
            default:
                throw new IllegalArgumentException("Invalid type");
        }

    }
    public void Server() {
        System.out.println("Web server is developed with " + framework + ".");
    }
}
