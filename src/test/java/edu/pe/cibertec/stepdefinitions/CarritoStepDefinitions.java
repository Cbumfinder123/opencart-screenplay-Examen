package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.questions.ContadorDelCarrito;
import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.By;

public class CarritoStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @When("the user adds the product {string} to the cart")
    public void addProductToCart(String product) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.conNombre(product)
        );
    }

    @Then("the cart should show {string}")
    public void verifyCartCount(String expected) {
        try { Thread.sleep(2000); } catch (Exception e) {}
        String cartText = OnStage.theActorInTheSpotlight().asksFor(ContadorDelCarrito.count());
        MatcherAssert.assertThat(cartText, Matchers.containsString(expected));
    }

    @And("navigates to the cart")
    public void navigateToCart() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("cart button").located(By.cssSelector("#cart > button")))
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void verifyProductInCart(String productName) {
        try { Thread.sleep(2000); } catch (Exception e) {}
        String cartText = Target.the("cart content")
                .located(By.cssSelector("body"))
                .resolveFor(OnStage.theActorInTheSpotlight())
                .getText();
        MatcherAssert.assertThat(cartText, Matchers.containsString(productName));
    }
}