package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import java.util.List;
import java.util.stream.Collectors;

public class ResultadosDeBusqueda implements Question<List<String>> {

    public static ResultadosDeBusqueda titles() {
        return new ResultadosDeBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return Target.the("product titles")
                .located(By.cssSelector(".product-thumb h4 a"))
                .resolveAllFor(actor)
                .stream()
                .map(e -> e.getText())
                .collect(Collectors.toList());
    }
}