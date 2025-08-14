package org.example.usermanagement.Repository;

import jdk.dynalink.linker.LinkerServices;
import org.example.usermanagement.Model.UsersDTO;

import java.util.List;
import java.util.Map;

public interface UserRepository {
    List<UsersDTO> getAllUsers();
    UsersDTO findByUsername(String username);
    UsersDTO findById(String id);
    UsersDTO updateUser(String id, UsersDTO user);
    void deleteUser(String id);
    Map<String, String> loginUser(String username, String password);


}
