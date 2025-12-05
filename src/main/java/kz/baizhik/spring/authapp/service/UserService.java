package kz.baizhik.spring.authapp.service;

import kz.baizhik.spring.authapp.entites.User;

public interface UserService {
    User addUser(User user);
//    User exist(String email);
    User login(String email, String password);

}
