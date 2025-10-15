package components;

import org.openqa.selenium.By;

public class Label extends AppiumControl{
    public Label(By locator) {
        super(locator);
    }

    public String getContentDesc() {
        findControl();
        return control.getAttribute("content-desc");
    }

    public boolean containsText(String... values) {
        String content = getContentDesc();
        for (String value : values) {
            if (!content.contains(value)) {
                return false;
            }
        }
        return true;
    }

}