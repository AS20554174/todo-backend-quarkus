package com.todoapp.rest;
 
import com.todoapp.model.Todo;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
 
@Path("/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class Todos {
 
    @GET
    public List<Todo> getAllTodos() {
        return Todo.listAll();
    }
 
    @GET
    @Path("/{id}")
    public Todo getTodoById(@PathParam("id") Long id) {
        return Todo.findById(id);
    }
 
    @POST
    @Transactional
    public Response create(Todo todo) {
        todo.persist();
        return Response.status(Response.Status.CREATED).entity(todo).build();
    }
 
    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Todo updatedTodo) {
        Todo existing = Todo.findById(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        existing.title = updatedTodo.title;
        existing.task = updatedTodo.task;
        existing.completed = updatedTodo.completed;
        return Response.ok(existing).build();
    }
 
    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Todo.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}