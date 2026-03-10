package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

import org.acme.entity.Todo;
import org.acme.service.TodoService;

@Path("/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TodoResource {

    @Inject
    TodoService todoService;

    @GET
    public List<Todo> getAll() {
        return todoService.listAll();
    }

    @POST
    public Response create(Todo todo) {
        return Response.status(Response.Status.CREATED)
                       .entity(todoService.create(todo))
                       .build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Todo todo = todoService.findById(id);
        if (todo == null)
            return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(todo).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Todo todo) {
        Todo updated = todoService.update(id, todo);
        if (updated == null)
            return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        if (todoService.delete(id))
            return Response.noContent().build();
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}