package org.rest.api.applicationApi;

import io.restassured.response.Response;
import org.rest.api.RestResourse;
import org.rest.api.Route;
import org.rest.pojo.MainBody;

import static org.rest.api.Route.ACCESS_TOKEN;
import static org.rest.api.Route.ENDPOINT;

public class WorkspaceApi {

    public static Response getSingleWorkspace(String id){
        return RestResourse.getSingleWorkspace(id, ACCESS_TOKEN,ENDPOINT+"/");
    }

    public static Response getWorkspaceAfterDeleteCall(String id){
        return RestResourse.getWorkspaceAfterDeleteCall(id, ACCESS_TOKEN,ENDPOINT+"/");
    }

    public static Response getAllWorkpaces(){
        return RestResourse.getAllWorkpaces(ACCESS_TOKEN, ENDPOINT);
    }

    public static Response post(String mainBody){
        return RestResourse.post(mainBody, ACCESS_TOKEN, ENDPOINT);
    }

    public static Response post(String token, String mainBody){
        return RestResourse.post(mainBody, token, ENDPOINT);
    }

    public static Response put(String mainBody, String id){
        return RestResourse.put(mainBody,id, ACCESS_TOKEN,ENDPOINT+"/");
    }

    public static Response delete(String id){
        return RestResourse.delete(id, ACCESS_TOKEN,ENDPOINT+"/");
    }

}