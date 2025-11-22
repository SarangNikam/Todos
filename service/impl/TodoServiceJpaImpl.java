package FirstProject.TODOS.service.impl;

import FirstProject.TODOS.dao.TodoDaoRepository;
import FirstProject.TODOS.models.Todo;
import FirstProject.TODOS.service.TodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class TodoServiceJpaImpl  implements TodoService {


    Logger logger= LoggerFactory.getLogger(TodoServiceJpaImpl.class);
    @Autowired
    private TodoDaoRepository todoDaoRepository;
    @Override
    public Todo createTodo(Todo todo) {
//        Todo createdTodo = todoDaoRepository.save(todo);
//        logger.info("Todo created:{}",createdTodo.getId());
        return todoDaoRepository.save(todo);
    }

    @Override
    public List<Todo> getALlTodos() {
        return todoDaoRepository.findAll();
    }

    @Override
    public Todo getTodo(int todoId) {
        return todoDaoRepository.findById(todoId).orElseThrow(()-> new RuntimeException("todo not found with this id"));
    }

    @Override
    public Todo upadateTodo(int todoId, Todo todo) {
        Todo todo1 = todoDaoRepository.findById(todoId).orElseThrow(() -> new RuntimeException("todo not found with this id"));
        todo1.setStatus(todo.getStatus());
        todo1.setContent(todo.getContent());
        todo1.setTitle(todo.getTitle());


        return todoDaoRepository.save(todo1);
    }

    @Override
    public void deleteTodo(int todoId) {
        Todo todo = todoDaoRepository.findById(todoId).orElseThrow(() -> new RuntimeException("todo not found with this id"));
        todoDaoRepository.delete(todo);

    }
}
