package fr.urn.mastersime.banqueimages.controller;

import jakarta.servlet.http.HttpServletRequest;

public abstract class Command {

    public abstract String execute(HttpServletRequest request);

}