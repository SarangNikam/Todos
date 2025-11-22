package FirstProject.TODOS;

import FirstProject.TODOS.dao.TodoDao;
import FirstProject.TODOS.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class TodosApplication implements CommandLineRunner {

    @Autowired
    private TodoDao todoDao;
	public static void main(String[] args) {

		SpringApplication.run(TodosApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {


//        Todo todo=new Todo();
//        todo.setId(103);
//        todo.setTitle("Learning spring boot");
//        todo.setStatus("Pending");
//        todo.setContent("learning");
//        todo.setAddeddate(new Date());
//        todo.setTodoDate(new Date());
//
//        todoDao.saveTodo(todo);
//
//        todoDao.getTodo(103);

    }
}
