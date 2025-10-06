package com.sqa.jqueryui.automation.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;

import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.*;

public class SeleccionarCampoFecha implements Interaction{
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
        Switch.toFrame(0),
        Click.on(DATE)
        );

    }

    public static SeleccionarCampoFecha seleccionarCampoFecha(){
        return new SeleccionarCampoFecha();
    }

}
