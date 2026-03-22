package com.example.user.model.dao;

import com.example.user.model.User;

    public interface UserInterface {
        boolean registerUser(User user);
        User loginUser(String email, String password);


}
