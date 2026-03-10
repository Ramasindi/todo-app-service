package org.acme.service;

import java.util.List;

import org.acme.entity.Todo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TodoService {


    public List<Todo> listAll() {
        return Todo.listAll();
    }

    @Transactional
    public Todo create(Todo todo) {
        todo.persist();
        return todo;
    }

    public Todo findById(Long id) {
        return Todo.findById(id);
    }

    @Transactional
    public Todo update(Long id, Todo updated) {
        Todo todo = Todo.findById(id);
        if (todo != null) {
            todo.task = updated.task;
            todo.completed = updated.completed;
        }
        return todo;
    }

    @Transactional
    public boolean delete(Long id) {
        Todo todo = Todo.findById(id);
        if (todo != null) {
            todo.delete();
            return true;
        }
        return false;
    }
}