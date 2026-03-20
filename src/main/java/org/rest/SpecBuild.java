package org.rest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.rest.api.Route.URI;

public class SpecBuild {

    public static RequestSpecification getRequestSpec(){
            return new RequestSpecBuilder().
                    setBaseUri(URI).
                    setContentType(ContentType.JSON).
                    log(LogDetail.ALL).
                    build();
    }

    public static ResponseSpecification getResponseSpec(){
        return new ResponseSpecBuilder().
                log(LogDetail.STATUS).
                log(LogDetail.BODY).
//                log(LogDetail.)
                build();
    }
}