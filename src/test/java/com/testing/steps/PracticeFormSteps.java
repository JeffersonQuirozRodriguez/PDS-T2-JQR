package com.testing.steps;

import com.testing.pages.PracticeFormPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.core.annotations.*;
import org.openqa.selenium.WebDriver;


import static org.junit.jupiter.api.Assertions.*;
public class PracticeFormSteps {

    @Managed
    WebDriver driver;

    PracticeFormPage formPage;


    @Given("el usuario navega al Practice Form")
    public void navegarAlFormulario() {
        formPage.openPage();
    }

    @When("ingresa el nombre {string}")
    public void ingresaNombre(String nombre) {
        formPage.enterFirstName(nombre);
    }

    @And("ingresa el apellido {string}")
    public void ingresaApellido(String apellido) {
        formPage.enterLastName(apellido);
    }

    @And("ingresa el email {string}")
    public void ingresaEmail(String email) {
        formPage.enterEmail(email);
    }

    @And("selecciona el genero {string}")
    public void seleccionaGenero(String genero) {
        formPage.selectGender(genero);
    }

    @And("ingresa el numero movil {string}")
    public void ingresaNumeroMovil(String numero) {
        formPage.enterMobile(numero);
    }

    @And("selecciona el hobby {string}")
    public void seleccionaHobby(String hobby) {
        formPage.selectHobby(hobby);
    }

    @And("ingresa la direccion {string}")
    public void ingresaDireccion(String direccion) {
        formPage.enterAddress(direccion);
    }

    @And("hace clic en Submit")
    public void haceClickSubmit() {
        formPage.clickSubmitJS();
    }

    @Then("debe aparecer el modal de confirmacion")
    public void debeAparecerModal() {
        assertTrue(formPage.isModalDisplayed());
    }

    @And("el titulo del modal debe ser {string}")
    public void tituloModalDebeSer(String esperado) {
        assertEquals(esperado, formPage.getModalTitle());
    }

    @And("el modal debe mostrar el nombre completo {string}")
    public void modalDebeMostrarNombre(String esperado) {
        assertTrue(formPage.getModalName().contains(esperado));
    }
    @Then("el modal no debe aparecer")
    public void modalNoDebeAparecer() {
        assertTrue(formPage.modalShouldNotAppear(),
                "El modal apareció, pero no debería.");
    }

    @Then("los campos obligatorios deben marcarse en rojo")
    public void camposEnRojo() {
        assertTrue(formPage.requiredFieldsAreInvalid(),
                "Los campos obligatorios no están inválidos cuando deberían.");
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
