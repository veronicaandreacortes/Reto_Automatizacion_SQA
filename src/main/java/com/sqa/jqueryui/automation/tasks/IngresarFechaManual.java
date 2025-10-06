package com.sqa.jqueryui.automation.tasks;

import com.sqa.jqueryui.automation.interactions.SeleccionarCampoFecha;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.*;


public class IngresarFechaManual implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SeleccionarCampoFecha.seleccionarCampoFecha(),
                Enter.theValue("09/15/2025").into(DATE)
        );
    }
    public static IngresarFechaManual ingresarFechaManual(){
        return new IngresarFechaManual();
    }
}
