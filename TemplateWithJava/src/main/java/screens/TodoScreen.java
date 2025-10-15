package screens;

import components.Button;
import components.Label;
import components.TextBox;
import io.appium.java_client.AppiumBy;

public class TodoScreen {

    public Button addTodoButton = new Button(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.vrproductiveapps.whendo:id/fab\")"));
    public TextBox titleTodoTextBox = new TextBox(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.vrproductiveapps.whendo:id/noteTextTitle\")"));
    public TextBox noteTodoTextBox = new TextBox(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.vrproductiveapps.whendo:id/noteTextNotes\")"));
    public Button saveTodoButton = new Button(new AppiumBy.ByAccessibilityId("Save"));
    public Label listTodo = new Label(new AppiumBy.ByAndroidUIAutomator("new UiSelector().resourceId(\"com.vrproductiveapps.whendo:id/home_list_item_text\")"));

    public void addTodo(String title, String note) {
        addTodoButton.click();
        titleTodoTextBox.setText(title);
        noteTodoTextBox.setText(note);
        saveTodoButton.click();
    }

    public String getListTodo() {
        return listTodo.getText();
    }
}
