package FirstProject.TODOS.dao;

import FirstProject.TODOS.models.Todo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
public class TodoDao {
    Logger logger= LoggerFactory.getLogger(TodoDao.class);

    private JdbcTemplate template;

    public TodoDao(@Autowired JdbcTemplate template) {
        this.template = template;
        //create table if not exist
        String createTable="create table if not exists todos(" +
                "id int primary key," +
                "title varchar(50) not null," +
                "content varchar(100)," +
                "status varchar(10)" +
//                "addedDate dateTime," +
//                "todoDate dateTime" +
                ")";
        int update=template.update(createTable);
        logger.info("Todo table created {}",update);

    }



    public JdbcTemplate getTemplate() {
        return template;
    }

    public void setTemplate(JdbcTemplate template) {
        this.template = template;
    }

   //save todo in database
    public Todo saveTodo(Todo todo){
    String insetQuery="insert into todos(id,title,content,status)values(?,?,?,?,?,?)";
    int rows=template.update(insetQuery,todo.getId(),todo.getTitle(),todo.getContent(), todo.getStatus());
    logger.info("JDBC Operation : {} inserted",rows);
    return todo;
    }

    //get all todo from database

    //get single todo from database
    public Todo getTodo(int id){
        String query="select * from todos where id=?";

        Map<String, Object> todoData = template.queryForMap(query, id);
        logger.info("Todo: {}",todoData);
        Todo todo=new Todo();

        todo.setId((int)todoData.get("id"));
        todo.setContent((String)todoData.get("content"));
        todo.setStatus((String)todoData.get("Status"));
//        todo.setAddeddate((Date)todoData.get("AddedDate"));
//        todo.setTodoDate((Date)todoData.get("todoDate"));
        return todo;


    }

    //update todo

    //delete todo from database
}
