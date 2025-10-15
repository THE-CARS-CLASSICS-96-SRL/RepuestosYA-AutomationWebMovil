import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import core.session.Session;
import screens.TodoScreen;

public class BaseSession {

    TodoScreen todoScreen = new TodoScreen();

    @BeforeEach
    public void before() {
    }

    @AfterEach
    public void after() {
        Session.getInstance().closeApp();
    }
}
