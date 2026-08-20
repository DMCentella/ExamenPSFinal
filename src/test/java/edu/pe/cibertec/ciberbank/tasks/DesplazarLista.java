package edu.pe.cibertec.ciberbank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;

import java.util.Map;

import io.appium.java_client.android.AndroidDriver;

public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }

        AndroidDriver androidDriver = (AndroidDriver) driver;

        androidDriver.executeScript(
                "mobile: swipeGesture",
                Map.of(
                        "left", 0,
                        "top", 300,
                        "width", 1080,
                        "height", 1500,
                        "direction", "up",
                        "percent", 0.10
                )
        );
    }
}