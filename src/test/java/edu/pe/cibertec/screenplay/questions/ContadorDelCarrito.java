package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ContadorDelCarrito implements Question<String> {

    public static ContadorDelCarrito count() {
        return new ContadorDelCarrito();
    }

    @Override
    public String answeredBy(Actor actor) {
        try { Thread.sleep(2000); } catch (Exception e) {}
        return Target.the("cart counter")
                .located(By.cssSelector("#cart > button"))
                .resolveFor(actor)
                .getText()
                .trim();
    }
}