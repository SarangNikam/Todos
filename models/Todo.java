package FirstProject.TODOS.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;
@Entity
@Table(name = "jpa_todos")
public class Todo {
    @Id
     private int id;
    @Column(name="Todo_Title",length=100)
     private String title;
    @Column(name = "Todo_Content",length=100)
     private String content;
    @Column(name = "Todo_Status",length=50)
    private String status;

//    private Date addeddate;
//    @JsonFormat(pattern="dd/MM/yyyy")
//    private  Date todoDate;


    public Todo(int id, String title, String content, String status) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.status = status;
//        this.addeddate=addeddate;
//        this.todoDate=todoDate;
    }

    public Todo() {

    }

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getContent() {

        return content;
    }

    public void setContent(String content) {

        this.content = content;
    }

    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }
//    public Date getAddeddate() {
//        return addeddate;
//    }
//
//    public void setAddeddate(Date addeddate) {
//        this.addeddate = addeddate;
//    }
//
//
//
//    public Date getTodoDate() {
//        return todoDate;
//    }
//
//    public void setTodoDate(Date todoDate) {
//        this.todoDate = todoDate;
//    }

    @Override
    public String toString() {
        return "Todo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", status='" + status + '\'' +
//                ", addeddate=" + addeddate +
//                ", todoDate=" + todoDate +
                '}';
    }

}
