package com.example.CRUD.Service;

import com.example.CRUD.Model.Users;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    public Users addUsersData(Users user);
    public List<Users> getUsersData();
    public String updateUsersData(Users User);
//    public String updateUsersData(int id, Users user);
    public String deleteUsersData(int id);
}
