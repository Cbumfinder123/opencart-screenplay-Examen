package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the register page")
    public void navigateToRegisterPage() {
        OnStage.theActorCalled("Rodrigo").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void fillForm(String firstName, String lastName, String email, String phone, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.conDatos(firstName, lastName, email, phone, password)
        );
    }

    @And("accepts the privacy policy")
    public void acceptPrivacyPolicy() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("privacy policy").located(By.name("agree")))
        );
    }

    @And("clicks on continue")
    public void clickContinue() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("continue").located(By.cssSelector("input[value='Continue']")))
        );
    }
}