package cucumber_Stepdefs;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class Class1_stepdefs {

	@Given("^User launches Browser$")
    public void user_launches_browser() throws Throwable {
        System.out.println("Step1");
    }

    @When("^search results are avialable click on 2nd link$")
    public void search_results_are_avialable_click_on_2nd_link() throws Throwable {
    	System.out.println("Step2");
    }

    @Then("^User opens google$")
    public void user_opens_google() throws Throwable {
    	System.out.println("Step3");
    }

    @And("^Searches for a (.+)$")
    public void searches_for_a(String keyword) throws Throwable {
    	System.out.println("Step4");
    }

}
