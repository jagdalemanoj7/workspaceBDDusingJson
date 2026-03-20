package org.rest.utils;

import org.rest.pojo.MainBody;
import org.rest.pojo.Workspace;

public class WorkspacePayloadBuilder {

    public static MainBody buildWorkspace( String name, String type, String desc, String about ) {

        Workspace workspace = new Workspace();
        workspace.setName(name);
        workspace.setType(type);
        workspace.setDescription(desc);
        workspace.setAbout(about);

        MainBody mainBody = new MainBody();
        mainBody.setWorkspace(workspace);

        return mainBody;
    }
}