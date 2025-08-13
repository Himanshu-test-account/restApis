package org.example.restApis;
import org.example.service.UserService; // Ensure this import matches the package structure
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
// import springaoptut.service.UserService; // Removed incorrect import
// import org.example.restApis.service.UserService; // Use the correct package path for UserService
// TODO: Update the import below to the correct package where UserService is defined
// import your.actual.package.UserService;

@RestController
public class Api
{

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String userLogin() {
        // Call the method in MainService, which in turn calls the UserService
        userService.logIn();
        return "User login endpoint called successfully!";
    }
}