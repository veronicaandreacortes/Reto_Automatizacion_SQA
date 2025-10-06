package com.sqa.jqueryui.automation.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.util.EnvironmentVariables;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirNavegador implements Task {

    private EnvironmentVariables environmentVariables;

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(environmentVariables.getProperty("UrlDatepicker")));

    }

    public static Performable en() {
        return instrumented (AbrirNavegador.class);
    }
}
