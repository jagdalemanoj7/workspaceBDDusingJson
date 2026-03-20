package org.rest.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.rest.SpecBuild.getRequestSpec;
import static org.rest.SpecBuild.getResponseSpec;

public class RestResourse {

    public static Response getSingleWorkspace(String id, String token, String path){
        return given().spec(getRequestSpec()).
                        header("X-Api-Key", "PMAK-"+ token).
//                        pathParam("id",id). // Add the workspace id as path param to display workspace details.
                when().
                        get(path+id).
                then().
                        spec(getResponseSpec()).
                        extract().response();
    }

    public static Response getWorkspaceAfterDeleteCall(String id, String token, String path){
        return given().spec(getRequestSpec()).
                header("X-Api-Key", "PMAK-"+ token).
//                pathParam("id",id). // Add the workspace id as path param to display workspace details.
                        when().
                get(path+id).
                then().
                spec(getResponseSpec()).
                extract().response();
    }

    public static Response getAllWorkpaces(String token, String path){
        return
                given().
                        spec(getRequestSpec()).
                        header("X-Api-Key", "PMAK-"+ token).
                when().
                        get(path).
                then().
                        spec(getResponseSpec()).
                        extract().response();
    }

    public static Response post(String mainBody, String token, String path){
        return given().
                        spec(getRequestSpec()).
                        body(mainBody).
                        header("X-Api-Key", "PMAK-"+ token).
                when().
                        post(path).
                then().
                        spec(getResponseSpec()).
                        extract().response();
    }

    public static Response put(Object mainBody, String id, String token, String path){
        return given().
                        spec(getRequestSpec()).
                        body(mainBody).
                        header("X-Api-Key", "PMAK-"+ token).
                when().
                        put(path+id).
                then().
                        spec(getResponseSpec()).
                        extract().response();
    }

    public static Response delete(String id, String token, String path){
        return given().
                        spec(getRequestSpec()).
                        header("X-Api-Key", "PMAK-"+ token).
                when().
                        delete(path+id).
                then().
                        spec(getResponseSpec()).
                        extract().response();
    }
}