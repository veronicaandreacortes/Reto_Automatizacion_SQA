package com.sqa.jqueryui.automation.stepdefinitions;

import com.sqa.jqueryui.automation.questions.ValidarFechaSeleccionada;
import com.sqa.jqueryui.automation.questions.ValidarPermiteIngresoManual;
import com.sqa.jqueryui.automation.tasks.AbrirNavegador;
import com.sqa.jqueryui.automation.tasks.IngresarFechaManual;
import com.sqa.jqueryui.automation.tasks.SeleccionarDiaMesActual;
import com.sqa.jqueryui.automation.tasks.SeleccionarDiaSiguienteMes;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;


public class DatepickerStepDefinitions {

    @Before
    public void set_the_stage(){

        setTheStage(new OnlineCast());
    }

    @Given("Abro la pagina principal de JQuery Datepicker")
    public void abro_la_pagina_principal_de_j_query_datepicker() {

        theActorCalled("vero").wasAbleTo(AbrirNavegador.en());
    }

    @When("En el campo Date Selecciono el día (.*) del mes actual$")
    public void en_el_campo_date_selecciono_el_día_del_mes_actual(String dia) {

        theActorInTheSpotlight().attemptsTo(SeleccionarDiaMesActual.seleccionarDiaMesActual(dia));
    }

    @Then("Valido que la fecha seleccionada (.*) aparece en el campo de texto$")
    public void valido_que_la_fecha_seleccionada_aparece_en_el_campo_de_texto(String fecha) {
        theActorInTheSpotlight().should(
                seeThat(ValidarFechaSeleccionada.coincide(fecha), is(true)));
    }

    @When("Navego hasta el próximo mes selecciono el dia (.*)$")
    public void navego_hasta_el_próximo_mes_y_selecciono_el_día(String diaMesSig)  {
        theActorInTheSpotlight().attemptsTo(SeleccionarDiaSiguienteMes.seleccionarDiaSiguienteMes(diaMesSig));
    }

    @When ("Intento ingresar una fecha manualmente en el campo de texto")
    public void intento_ingresar_una_fecha_manualmente_en_el_campo_de_texto(){
        theActorInTheSpotlight().attemptsTo(IngresarFechaManual.ingresarFechaManual());

    }
    @Then ("Valido que no se permite la edición manual")
    public void valido_que_no_se_permite_la_edición_manual(){
        theActorInTheSpotlight().should(
                seeThat(ValidarPermiteIngresoManual.validarPermiteIngresoManual(), is(true))
        );

    }

}
