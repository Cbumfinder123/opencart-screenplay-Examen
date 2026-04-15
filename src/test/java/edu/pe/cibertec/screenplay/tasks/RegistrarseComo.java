package edu.pe.cibertec.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String password;

    public RegistrarseComo(String nombre, String apellido, String email, String telefono, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
    }

    public static RegistrarseComo conDatos(String nombre, String apellido, String email, String telefono, String password) {
        return Tasks.instrumented(RegistrarseComo.class, nombre, apellido, email, telefono, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(Target.the("first name").located(By.id("input-firstname"))),
                Enter.theValue(apellido).into(Target.the("last name").located(By.id("input-lastname"))),
                Enter.theValue(email).into(Target.the("email").located(By.id("input-email"))),
                Enter.theValue(telefono).into(Target.the("phone").located(By.id("input-telephone"))),
                Enter.theValue(password).into(Target.the("password").located(By.id("input-password"))),
                Enter.theValue(password).into(Target.the("confirm").located(By.id("input-confirm")))
        );
    }
}