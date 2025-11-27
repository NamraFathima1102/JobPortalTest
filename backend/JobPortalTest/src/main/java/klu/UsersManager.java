package klu;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UsersManager {
	@Autowired
	UsersRepository UR;
	@Autowired
	EmailManager EM;
	
	
	public String addUser(Users U) {
		try {
			
		 if (UR.findByEmail(U.getEmail()).isPresent()) {
	            return "User already exists";
	       }
		        
			UR.save(U);
			return "User registed Successfully";
		}catch(Exception e){
			return e.toString();
		}		
	}
	
	// Read (Get all users)
    public List<Users> getAllUsers() {
        return UR.findAll();
       
    }

    
    public Optional<Users> getUserByEmail(String mid) {
        return UR.findById(mid);
    }

    // Update (Modify existing user)
    public String updateUser(String mid, Users updatedUser) {
        if (UR.existsById(mid)) {
            updatedUser.setEmail(mid); // Ensure the ID remains the same
            UR.save(updatedUser);
            return "User updated successfully";
        }
        return "User not found";
    }

    // Delete (Remove a user by mailID)
    public String deleteUser(String mid) {
        if (UR.existsById(mid)) {
            UR.deleteById(mid);
            return "User deleted successfully";
        }
        return "User not found";
    }
    
    
    public String sendMail(String email)
	{
//		Users u=UR.findById(email).get();
//		String to=u.getEmail();
//    	String to=email;
//		String sub="Password Recovery from DB";
//		String message= "Test message ";
//		String message= "Dear user "+u.getFullname()+", "+"your password is "+u.getPassword();
//    	return EM.sendMail(email, sub, message);
    	
    	String to=email;
		String sub="Semester 2.2 Result";
		String message= "ALL PASS with O Grade ";
		return EM.sendMail(to, sub, message);		
	}
    
    public String sendPwd(String email)
   	{
   		Users u=UR.findById(email).get();
   		String to=u.getEmail();
//       	String to=email;
   		String sub="Password Recovery from DB";   	
   		String message= "Dear user "+u.getFullname()+", "+"your password is "+u.getPassword();
       	return EM.sendMail(to, sub, message);
       	
//       	String to=email;
//   		String sub="Semester 2.2 Result";
//   		String message= "ALL PASS with O Grade ";
//   		return EM.sendMail(to, sub, message);		
   	}
	
}
