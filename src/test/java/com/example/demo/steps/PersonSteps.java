package com.example.demo.steps;

import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

public class PersonSteps {

    @Autowired
    private TestRestTemplate restTemplate;

    private ResponseEntity<String> response;

    @Value("${test.message}")
    private String testMessage;

    @Value("${test.environment}")
    private String testEnvironment;

    @Given("the application is running")
    public void the_app_is_running() {}

    @When("I request GET {string}")
    public void i_request_get(String path) {
        response = restTemplate.getForEntity(path, String.class);
    }

    @Then("I should see at least 2 persons")
    public void i_should_see_persons() {
        System.out.println("Test Message: " + testMessage);
        System.out.println("Test Environment: " + testEnvironment);

        System.out.println("###################################################");
        System.out.println(response.getBody());
        assertThat(response.getBody()).contains("Alice").contains("Bob");
    }
}
