package helpers.Permissions;

import org.openqa.selenium.By;

import components.Button;

public class LocationPermission {

    public Button WhileUsingAppButton = new Button(By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"));
    public Button OnlyThisTimeButton = new Button(By.id("com.android.permissioncontroller:id/permission_allow_one_time_button"));
    public Button DontAllowButton = new Button(By.id("com.android.permissioncontroller:id/permission_deny_button"));
    
}
