package org.rest.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.rest.JsonUtils;
import org.rest.api.applicationApi.WorkspaceApi;
import org.rest.pojo.MainBody;
import org.rest.utils.WorkspacePayloadBuilder;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.rest.api.Route.*;

public class WorkspaceJsonApiSteps {

    private static String workspaceId;
    private String requestBody;
    private Response response;

    @Given("I have a workspace payload")
    public void i_have_workspace_payload() {
        requestBody = JsonUtils.readJsonFile(CREATE_WORKSPACE);
    }

    @When("I create the workspace using json body")
    public void create_the_workspace() {
        response = WorkspaceApi.post(requestBody);
        JsonPath jp = new JsonPath(response.asString());
        workspaceId = jp.getString("workspace.id");
    }

    @Then("the response status code should be {int}")
    public void validate_status_code(int statusCode) {
        assertThat(response.statusCode(), equalTo(statusCode));
    }

    @Then("workspace id should be generated")
    public void workspace_id_generated() {
        assertThat(workspaceId, matchesPattern("[a-z0-9-]{36}"));
    }

    @Then("workspace name should be {string}")
    public void workspace_name_should_be(String name) {
        assertThat(response.path("workspace.name").toString(), equalTo(name));
    }

    @Given("a workspace already exists")
    public void workspace_already_exists() {
        assertThat(workspaceId, matchesPattern("[a-z0-9-]{36}"));
    }

    @When("I send GET request for that workspace")
    public void get_workspace() {
        response = WorkspaceApi.getSingleWorkspace(workspaceId);
    }

    @When("I update workspace using json body")
    public void update_workspace() {
        requestBody = JsonUtils.readJsonFile(UPDATE_WORKSPACE);
        response = WorkspaceApi.put(requestBody, workspaceId);
    }

    @When("I delete the workspace")
    public void delete_workspace() {
        response = WorkspaceApi.delete(workspaceId);
    }

    @Then("workspace should not exist anymore")
    public void workspace_should_not_exist() {
        response = WorkspaceApi.getWorkspaceAfterDeleteCall(workspaceId);
//        assertThat(response.statusCode(), equalTo(404));
    }

    @Then("error name should be {string}")
    public void error_name_should_be(String name){
        assertThat(response.path("error.name").toString(), equalTo(name));
    }

    @Then("error message should be {string}")
    public void error_message_should_be(String name){
        assertThat(response.path("error.message").toString(), equalTo(name));
    }

    @Given("I have a workspace payload without workspace name")
    public void i_have_workspace_payload_wihtout_name() {
        requestBody = JsonUtils.readJsonFile(FAULTY_WORKSPACE);
    }

    @When("I create the workspace using json body with expired token")
    public void create_the_workspace_with_expired_token() {
        response = WorkspaceApi.post(EXPIRED_TOKEN,requestBody);
        JsonPath jp = new JsonPath(response.asString());
        workspaceId = jp.getString("workspace.id");
    }
}