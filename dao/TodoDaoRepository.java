package FirstProject.TODOS.dao;

import FirstProject.TODOS.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoDaoRepository extends JpaRepository<Todo,Integer>{
}
