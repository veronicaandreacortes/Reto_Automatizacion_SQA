package com.sqa.jqueryui.automation.questions;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Value;
import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.*;

public class ValidarFechaSeleccionada implements Question {

    public static String fecha;
        public ValidarFechaSeleccionada(String fecha){
        ValidarFechaSeleccionada.fecha = fecha;
    }

    @Override
    public Object answeredBy(Actor actor) {


        String fechaCampo = Value.of(DATE).answeredBy(actor).toString().trim();



       actor.attemptsTo(
               Ensure.that(fechaCampo).contains(fecha)
        );

    return true;
    }

    public static ValidarFechaSeleccionada coincide(String fecha){
        return new ValidarFechaSeleccionada(fecha);
    }
}
