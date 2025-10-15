package helpers.Permissions;

import org.openqa.selenium.By;

import components.Button;

public class NotificationPermissionHelper {

    public Button AllowNotificationsButton = new Button(By.id("com.android.permissioncontroller:id/permission_allow_button"));
    public Button DontAllowNotificationsButton = new Button(By.id("com.android.permissioncontroller:id/permission_deny_button"));
    
}
