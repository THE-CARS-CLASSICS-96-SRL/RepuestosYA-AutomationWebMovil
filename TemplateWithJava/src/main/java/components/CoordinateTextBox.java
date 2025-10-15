package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import core.session.Session;

import java.time.Duration;
import java.util.Collections;

public class CoordinateTextBox extends AppiumControl {

    private final double xPercent;
    private final double yPercent;

    public CoordinateTextBox(By locator, double xPercent, double yPercent) {
        super(locator);
        this.xPercent = xPercent;
        this.yPercent = yPercent;
    }

    public void setText(String text) {
        findControl();
        WebElement element = control;
        Rectangle rect = element.getRect();

        int x = rect.getX() + (int) (rect.getWidth()  * xPercent);
        int y = rect.getY() + (int) (rect.getHeight() * yPercent);

        System.out.println("Tocando campo de texto en: (" + x + ", " + y + ")");

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        Session.getInstance().getDevice().perform(Collections.singletonList(tap));

        // Esperar un poco antes de enviar texto (para asegurar que el campo está listo)
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}

        // Enviar texto directamente al elemento localizado
        control.sendKeys(text);
    }

    public void clearSetText(String text) {
        findControl();
        // Limpiar el campo de texto
        control.clear();
        // Establecer el nuevo texto
        setText(text);
    }

}
