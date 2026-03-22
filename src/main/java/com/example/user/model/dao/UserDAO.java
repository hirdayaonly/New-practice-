package com.example.user.model.dao;

import com.example.user.model.User;
import com.example.utils.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO implements UserInterface {


    @Override
    public boolean registerUser(User user) {
        String sql = "INSERT INTO user(name,email,password,role) values(?,?,?,?)";
        try (Connection conn= DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,User.getName());
            ps.setString(1,User.getName());
            ps.setString(1,User.getName());
            ps.setString(1,User.getName());
            int row = ps.executeUpdate();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User loginUser(String email, String password){
        String sql = "SELECT * from user where email=?";
        try(Connection conn =DBConnection.getConnection();
            PreparedStatement ps= conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs =ps.executeQuery();
            while (rs.next()){
                String hashedPassword = rs.getString("password");
                if (BCrypt.checkpw(password, hashedPassword)){
                    return new User(
                            rs.getString("name"),
                            rs.getString("email"),
                            hashedPassword,
                            rs.getString("role")
                    );
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}