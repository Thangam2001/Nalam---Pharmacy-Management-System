package repository;

import db.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public boolean save(User user) {
        String insertQuery="INSERT INTO users (name,email,password,role) VALUES (?,?,?,?)";

        try(Connection connection= DBConnection.getCon(); PreparedStatement statement=connection.prepareStatement(insertQuery)){
            statement.setString(1,user.getName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPassword());
            statement.setString(4, String.valueOf(user.getRole()));

            int insert=statement.executeUpdate();
            if(insert>0){
                return true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;

    }

    public boolean isUserAlreadyExist(String email) {
        String query="SELECT COUNT(*) FROM users WHERE email=?";
        try(Connection connection=DBConnection.getCon();PreparedStatement statement=connection.prepareStatement(query)){
            statement.setString(1, email);
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                if(rs.getInt(1)>0){
                    return true;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean checkValidPassword(String email, String password) {
        String query="SELECT password FROM users WHERE email=?";
        try(Connection connection=DBConnection.getCon();PreparedStatement statement=connection.prepareStatement(query)){
            statement.setString(1, email);
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                if(rs.getString(1).equals(password)){
                    return true;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public User getUserDetails(String email) {
        User user=new User();
        String query="SELECT * FROM users WHERE email=?";
        try(Connection connection=DBConnection.getCon();PreparedStatement statement=connection.prepareStatement(query)){
            statement.setString(1, email);
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(User.Role.valueOf(rs.getString("role")));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return user;
    }

    public List<User> getAllUser() {
        List<User> userList=new ArrayList<>();
        String query="SELECT * FROM users where role=?";
        try(Connection connection=DBConnection.getCon();PreparedStatement statement=connection.prepareStatement(query)){
            statement.setString(1, User.Role.CUSTOMER.toString());
            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                User user=new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(User.Role.valueOf(rs.getString("role")));
                userList.add(user);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return userList;
    }
}
