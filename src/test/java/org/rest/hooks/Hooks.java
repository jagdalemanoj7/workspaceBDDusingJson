package org.rest.hooks;

import io.cucumber.java.Before;
import org.rest.SpecBuild;

import static io.restassured.RestAssured.*;

public class Hooks {

    @Before
    public void setup() {
        requestSpecification = SpecBuild.getRequestSpec();
        responseSpecification = SpecBuild.getResponseSpec();
    }

}