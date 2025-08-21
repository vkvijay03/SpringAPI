
package com.example.CRUD.ServiceImp;

import com.example.CRUD.Model.Users;
import com.example.CRUD.Repository.UserRepo;
import com.example.CRUD.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    public class UserServiceImplementation implements UserService {
        @Autowired
        UserRepo userRepo;

        @Override
        public Users addUsersData(Users user){
            if(!userRepo.existsById(user.getId())){
                return userRepo.save(user);
            }
            return null;
        }
        @Override
        public List<Users> getUsersData(){
            return userRepo.findAll();
        }

        @Override
        public String updateUsersData(Users user){
            if(userRepo.existsById(user.getId())){
                Optional<Users> users = userRepo.findById(user.getId());
                users.get().setName(user.getName());
                users.get().setAge(user.getAge());
                users.get().setRole(user.getRole());
                userRepo.save(users.get());
                return "Data Updated Successfully";
            }
            return null;
        }
        @Override
        public String deleteUsersData(int id){
            if(userRepo.existsById(id)) {
                userRepo.delete(userRepo.findById(id).get());
            }
            return "User Deleted";
        }
    }

//    @Override
//    public String updateUsersData(int id, Users user){
//        if(userRepo.existsById(id)){
//            Optional<Users> users = userRepo.findById(id);
//            users.get().setName(user.getName());
//            users.get().setAge(user.getAge());
//            users.get().setRole(user.getRole());
//            userRepo.save(users.get());
//            return "Data Updated Successfully";
//        }else{
//            return "Data Not Updated ";
//        }




