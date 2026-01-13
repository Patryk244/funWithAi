package com.example.caddinForFun.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route
public class MainView extends VerticalLayout {
    public MainView() {
        H1 h1 = new H1("Welcome to Caddin For Fun");
        add(h1);
    }
}