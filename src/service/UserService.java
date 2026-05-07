package service;

import exception.UserException;
import model.User;
import repository.UserRepository;

import java.util.List;

public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean isValidUser(User user) throws UserException {
        if(user==null){
            throw new UserException("User is null");
        }
        if(user.getName()==null || user.getName().isEmpty()){
            throw new UserException("Name is Cannot be null");
        }
        if(user.getEmail()==null || user.getEmail().isEmpty() || !user.getEmail().matches("[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
            throw new UserException("Invalid Email");
        }
        if(user.getPassword()==null || user.getPassword().isEmpty()){
            throw new UserException("Password cannot be null");
        }
        if(user.getPassword().length() < 8){
            throw new UserException("Password must be greater than 8 characters");
        }
        if(userAlreadyExist(user.getEmail())){
            throw new UserException("User with this email already exists");
        }

        return true;
    }

    public boolean userAlreadyExist(String email) {
        return userRepository.isUserAlreadyExist(email);
    }

    public boolean addUser(User user) {
        return userRepository.save(user);
    }

    public boolean validCredentials(User user) throws UserException {
        if(user==null){
            throw new UserException("User is null");
        }
        if(user.getPassword()==null || user.getPassword().isEmpty()){
            throw new UserException("Password cannot be null");
        }
        if(user.getEmail()==null || user.getEmail().isEmpty()){
            throw new UserException("Email cannot be null");
        }
        if(!userAlreadyExist(user.getEmail())){
            throw new UserException("User not exists");
        }
        if(!checkValidPassword(user.getEmail(), user.getPassword())){
            throw new UserException("Invalid Password");
        }
        return true;
    }

    private boolean checkValidPassword(String email, String password) {
        return userRepository.checkValidPassword(email, password);
    }

    public User getUserDetails(String email) {
        return userRepository.getUserDetails(email);
    }

    public List<User> getAllUser() {
        return userRepository.getAllUser();
    }
}
