package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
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

public class LoginStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the login page")
    public void navigateToLoginPage() {
        OnStage.theActorCalled("Rodrigo").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
        net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(
                OnStage.theActorInTheSpotlight()
        ).getDriver().manage().deleteAllCookies();
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void enterCredentials(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @And("clicks on the login button")
    public void clickLoginButton() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("login button").located(By.cssSelector("input[value='Login']")))
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void verifyNameInHeader(String name) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/edit")
        );
        String firstName = Target.the("first name field")
                .located(By.id("input-firstname"))
                .resolveFor(OnStage.theActorInTheSpotlight())
                .getValue();
        MatcherAssert.assertThat(firstName, Matchers.containsString(name));
    }
}