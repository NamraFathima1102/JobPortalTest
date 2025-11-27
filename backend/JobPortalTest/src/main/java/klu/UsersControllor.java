package klu;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UsersControllor {

    @Autowired
    private UsersManager UM;

    // 1. Create (Signup User)
    @PostMapping("/signup")
    public String signup(@RequestBody Users U) {
        return UM.addUser(U);
    }

    // 2. Read (Get all users)
    @GetMapping("/all")
    public List<Users> getAllUsers() {
    	System.out.println(".....................Data fetching............");
        return UM.getAllUsers();
    }

    // 3. Read (Get user by email)
    @GetMapping("/{email}")
    public Optional<Users> getUserByEmail(@PathVariable String email) {
        return UM.getUserByEmail(email);
    }

    // 4. Update (Modify user)
    @PutMapping("/{email}")
    public String updateUser(@PathVariable String email, @RequestBody Users updatedUser) {
        return UM.updateUser(email, updatedUser);
    }

    // 5. Delete (Remove user by email)
    @DeleteMapping("/{email}")
    public String deleteUser(@PathVariable String email) {
        return UM.deleteUser(email);
    }
    
    
    @PostMapping("/sendmail")
	public String sendMail(@RequestBody Users u)
	{    	
		return UM.sendMail(u.getEmail());
	}
    
    @PostMapping("/pwdresend")
 	public String pwdresend(@RequestBody Users u)
 	{    	
 		return UM.sendPwd(u.getEmail());
 	}
}



// Using API call or by the page we can call this method by using the URL

//1. POST    -    http://localhost:9090/users/signup
//2. Body -> Raw 
//{
//    "fullname":"srithar",
//    "email":"tryuiop@gmail.com",
//    "role":1,
//    "password":"123"
//}


//Using API call or by page 
//1. POST http://localhost:9090/users/sendmail
//2. BODY -> raw
//{
//    "fullname":"Elango",
//    "email":"elan77@gmail.com",
//    "role":1,
//    "password":"123"
//}

//This mail id is act as the " to address"



