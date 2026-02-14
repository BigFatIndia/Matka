package steps;

import io.cucumber.core.internal.com.fasterxml.jackson.core.type.TypeReference;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import testmodels.TestCaseModel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;


public class HomeStepsDefinition {
    @Given("I navigate to the Home Page")
    public void i_navigate_to_the_home_page() throws IOException {

        File f = new File("src/test/java/TestCase.json");

        System.out.println(f.getAbsoluteFile());

        ObjectMapper mapper = new ObjectMapper();

        TestCaseModel testCaseModel = mapper.convertValue(Files.newInputStream(f.toPath()),
                new TypeReference<TestCaseModel>() {

                });

        System.out.println(testCaseModel.endpoint_url);



    }
    @When("Navigate Forgot Password Link")
    public void navigate_forgot_password_link() {



    }
    @Then("I should see forgot password page")
    public void i_should_see_forgot_password_page() {


    }
}
