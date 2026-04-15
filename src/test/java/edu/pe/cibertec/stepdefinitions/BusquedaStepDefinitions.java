package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.By;
import java.util.List;

public class BusquedaStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user is on the OpenCart home page")
    public void navigateToHomePage() {
        OnStage.theActorCalled("Rodrigo").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart")
        );
    }

    @When("the user searches for the product {string}")
    public void searchProduct(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                BuscarProducto.conNombre(product)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void verifySearchResults(String productName) {
        List<String> titles = OnStage.theActorInTheSpotlight().asksFor(ResultadosDeBusqueda.titles());
        MatcherAssert.assertThat(titles, Matchers.hasItem(Matchers.containsString(productName)));
    }

    @Then("the user should see the message {string}")
    public void verifyMessage(String expectedMessage) {
        String pageText = Target.the("content")
                .located(By.cssSelector("body"))
                .resolveFor(OnStage.theActorInTheSpotlight())
                .getText();
        MatcherAssert.assertThat(pageText, Matchers.containsString(expectedMessage));
    }
}