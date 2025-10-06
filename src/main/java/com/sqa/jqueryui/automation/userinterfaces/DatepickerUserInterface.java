package com.sqa.jqueryui.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerUserInterface {

    public static final Target DATE = Target.the("fecha").located(By.id("datepicker"));
    public static final Target NEXT = Target.the("select next").located(By.xpath("//*[text()='Next']"));
    public static Target DYNAMIC_SEARCH_BY_TEXT(String text){
        return Target.the("").located(By.xpath("//*[text()='"+text+"']"));
    }

    public static Target DYNAMIC_SEARCH_BY_CONTAIN_TEXT(String text){
        return Target.the("").located(By.xpath("//*[contains(text()='"+text+"')]"));
    }

}
