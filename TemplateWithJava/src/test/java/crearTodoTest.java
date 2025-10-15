import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class crearTodoTest extends BaseSession {
    
    @Test
    public void testCrearAlarma() {
        todoScreen.addTodo("Hola", "Hola");
        String list = todoScreen.getListTodo();
        Assertions.assertTrue(list.contains("Hola"));

    }
}
