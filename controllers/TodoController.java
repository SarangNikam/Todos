package FirstProject.TODOS.controllers;

import FirstProject.TODOS.models.Todo;
import FirstProject.TODOS.service.TodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/todos")
public class TodoController {

    Logger logger= LoggerFactory.getLogger(TodoController.class);

    @Autowired
    private TodoService todoService;
    //create
    @PostMapping
    public Todo createHandler(@RequestBody Todo todo){
        //create todo
        Random random = new Random();
        int id =random.nextInt(999999);
        todo.setId(id);
//        Date currentDate=new Date();
//        logger.info("Current Date: {}",currentDate);
//        todo.setAddeddate(currentDate   );
        logger.info("Create Todo");

        //call service to get todo
        Todo todo1=todoService.createTodo(todo);
        return todo1;
    }

    //get all todo method
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodoHandle(){
        List<Todo> aLlTodos = todoService.getALlTodos();
        return new ResponseEntity<>(aLlTodos, HttpStatus.OK);
    }

    //get single todo
    @GetMapping("/{todoId}")
    public ResponseEntity<Todo> getSingleTodoHandler(@PathVariable int todoId){
        Todo todo = todoService.getTodo(todoId);
        return ResponseEntity.ok(todo);

    }

    //update todo
    @PutMapping("{todoId}")
    public ResponseEntity<Todo> updateTodoHandler(@RequestBody Todo todowithnewdetails,@PathVariable int todoId){
        Todo todo = todoService.upadateTodo(todoId, todowithnewdetails);
        return ResponseEntity.ok(todo);

    }
    @DeleteMapping("/{todoId}")
    public ResponseEntity<String> deleteTodoHandler(@PathVariable int todoId){
        todoService.deleteTodo(todoId);
        return ResponseEntity.ok("Todo successfully deleted");

    }
}
