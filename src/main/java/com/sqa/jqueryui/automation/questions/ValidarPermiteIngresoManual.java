package com.sqa.jqueryui.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebElement;

import static com.sqa.jqueryui.automation.userinterfaces.DatepickerUserInterface.DATE;

public class ValidarPermiteIngresoManual implements Question<Boolean> {
    @Override
    public Boolean answeredBy(Actor actor) {

        WebElement element = DATE.resolveFor(actor);

        String readonly = element.getAttribute("readonly");
        String disabled = element.getAttribute("disabled");

        return (readonly != null && readonly.equals("true")) ||
                (disabled != null && disabled.equals("true"));

    }

    public static ValidarPermiteIngresoManual validarPermiteIngresoManual (){
        return new ValidarPermiteIngresoManual();
    }
}
