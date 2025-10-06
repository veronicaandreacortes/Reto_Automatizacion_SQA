package com.sqa.jqueryui.automation.tasks;

import com.sqa.jqueryui.automation.interactions.SeleccionarCampoFecha;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;


import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.*;


public class SeleccionarDiaMesActual implements Task {

    public static String dia;
    public SeleccionarDiaMesActual(String dia) {
        SeleccionarDiaMesActual.dia = dia;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SeleccionarCampoFecha.seleccionarCampoFecha(),
                Click.on(DYNAMIC_SEARCH_BY_TEXT(dia))

        );

    }
    public static SeleccionarDiaMesActual seleccionarDiaMesActual(String dia){
        return new SeleccionarDiaMesActual(dia);
    }

}
