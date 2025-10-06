package com.sqa.jqueryui.automation.tasks;

import com.sqa.jqueryui.automation.interactions.SeleccionarCampoFecha;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;

import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.DYNAMIC_SEARCH_BY_TEXT;
import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.*;

public class SeleccionarDiaSiguienteMes implements Task {

    public static String diaMesSig;
    public SeleccionarDiaSiguienteMes (String diaMesSig) {
        SeleccionarDiaSiguienteMes.diaMesSig = diaMesSig;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                SeleccionarCampoFecha.seleccionarCampoFecha(),
                Click.on(NEXT),
                Click.on(DYNAMIC_SEARCH_BY_TEXT(diaMesSig)),
                Switch.toDefaultContext()

        );

    }

    public static SeleccionarDiaSiguienteMes seleccionarDiaSiguienteMes(String diaMesSig){
        return new SeleccionarDiaSiguienteMes(diaMesSig);
    }

}
