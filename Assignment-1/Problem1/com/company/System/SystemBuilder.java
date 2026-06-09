package com.company.System;

import com.company.InternetConnection;
import com.company.WebServer;

public class SystemBuilder {
    private InternetConnection internet_Connection;
    private WebServer webServer;

    public SystemBuilder setConnection(int connectionType) {
        this.internet_Connection = new InternetConnection(connectionType);
        return this;
    }

    public SystemBuilder setFramework(int framework) {
        this.webServer = new WebServer(framework);
        return this;
    }

    public void showSB() {
        internet_Connection.connection();
        webServer.Server();
    }

    public void showSystemDetails() {
        if (internet_Connection != null) {
            internet_Connection.connection();
        } else {
            System.out.println("No Internet Connection has been set.");
        }

        if (webServer != null) {
            webServer.Server();
        } else {
            System.out.println("No Web Server has been set.");
        }
    }
}
