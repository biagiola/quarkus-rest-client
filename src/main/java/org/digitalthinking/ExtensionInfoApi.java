package org.digitalthinking;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Set;

@Path("/extensions")
public class ExtensionInfoApi {

    @ConfigProperty(name="greeting")
    private String greeting;

    @Inject
    ExtensionInfo extensionInfo;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String ExtensionInfoApi() {
        Set<PersonRestClient.Extension> extension = extensionInfo.doSomething();

        StringBuilder serializedExtensions = new StringBuilder();
        for (PersonRestClient.Extension ext : extension) {
            serializedExtensions.append("ID: ").append(ext.id)
                    .append(", Name:").append(ext.name)
                    .append(", ShortName:").append(ext.shortName)
                    .append(", Keywords:").append(String.join(", ", ext.keywords))
                    .append("\n");
        }

        return serializedExtensions.toString();
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/custom/{name}")
    public String customHello(@PathParam("name") String name) {
        return greeting + " " + name;
    }
}
