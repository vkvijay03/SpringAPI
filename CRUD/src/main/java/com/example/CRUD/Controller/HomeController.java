package com.example.CRUD.Controller;

import com.example.CRUD.Model.Users;
import com.example.CRUD.ServiceImp.UserServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crud")
public class HomeController {

    @Autowired
    UserServiceImplementation userServiceImplementation;


    @PostMapping("/addUsersData")
    public ResponseEntity<Users> addUsersData(@RequestBody Users user){
        if(userServiceImplementation.addUsersData(user)==null){
            return new ResponseEntity<>(user, HttpStatus.BAD_REQUEST);
        }else{
            return new ResponseEntity<>(user, HttpStatus.OK);
        }

    }
    @GetMapping("/getUsersData")
    public ResponseEntity<List<Users>> getUserData(Users user){
        return new ResponseEntity<List<Users>>(userServiceImplementation.getUsersData(), HttpStatus.OK);
    }

    @PutMapping("/updateUsersData")
    public ResponseEntity<String> updateUsersData(@RequestBody Users user){
        if(userServiceImplementation.updateUsersData(user)!=null){
            return new ResponseEntity<String>("User Updated", HttpStatus.OK);
        }
        return new ResponseEntity<String>("Not Updated", HttpStatus.BAD_REQUEST);

    }

    @DeleteMapping("/deleteUsersdata")
    public ResponseEntity<String> deleteUsersData(@RequestParam("id") int id){
        if(userServiceImplementation.deleteUsersData(id)!=null){
            return new ResponseEntity<>("User Deleted", HttpStatus.OK);
        }
        return new ResponseEntity<>("User doesn't Exist", HttpStatus.BAD_REQUEST);
    }

//    @PutMapping("/updateUsersData")
//    public ResponseEntity<String> updateUsersData(@PathVariable int id, @RequestBody Users user){
//        if(userServiceImplementation.updateUsersData(id)!=null){
//            return new ResponseEntity<String>("User Updated", HttpStatus.OK);
//        }
//        return new ResponseEntity<String>("Not Updated", HttpStatus.BAD_REQUEST);
//    }




}
