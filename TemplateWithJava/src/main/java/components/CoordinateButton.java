package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import core.session.Session;

import java.time.Duration;
import java.util.Collections;

public class CoordinateButton extends AppiumControl {

    private final double xPercent;
    private final double yPercent;

    public CoordinateButton(By locator, double xPercent, double yPercent) {
        super(locator);
        this.xPercent = xPercent;
        this.yPercent = yPercent;
    }

    @Override
    public void click() {
        findControl();
        WebElement element = control;
        Rectangle rect = element.getRect();

        int x = rect.getX() + (int) (rect.getWidth()  * xPercent);
        int y = rect.getY() + (int) (rect.getHeight() * yPercent);

        System.out.println("Haciendo click en: (" + x + ", " + y + ")");

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Session.getInstance().getDevice().perform(Collections.singletonList(tap));
    }
}
