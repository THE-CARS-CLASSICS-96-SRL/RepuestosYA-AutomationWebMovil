package components;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import core.session.Session;

import java.time.Duration;
import java.util.Collections;

public class ScrollControl {

    private final double xPercent;
    private final double startYPercent;
    private final double endYPercent;

    public ScrollControl(double xPercent, double startYPercent, double endYPercent) {
        this.xPercent = xPercent;
        this.startYPercent = startYPercent;
        this.endYPercent = endYPercent;
    }

    public void scroll() {
        int screenWidth = Session.getInstance().getDevice().manage().window().getSize().width;
        int screenHeight = Session.getInstance().getDevice().manage().window().getSize().height;

        int startX = (int) (screenWidth * xPercent);
        int startY = (int) (screenHeight * startYPercent);
        int endY = (int) (screenHeight * endYPercent);

        System.out.println("Realizando scroll desde (" + startX + ", " + startY + ") hasta (" + startX + ", " + endY + ")");

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        Session.getInstance().getDevice().perform(Collections.singletonList(swipe));
    }
}
