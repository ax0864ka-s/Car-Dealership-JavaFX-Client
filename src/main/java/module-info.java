module java.rest.client {
    exports se.lu.ics;
    exports se.lu.ics.controllers;
    exports se.lu.ics.services;
    exports se.lu.ics.models;

    opens se.lu.ics.controllers to javafx.fxml;
    opens se.lu.ics.models to com.google.gson, javafx.base;

    requires com.google.gson;
    requires java.net.http;
    requires javafx.fxml;
    requires javafx.controls;
    requires transitive javafx.graphics;
    
}