package org.example;

import java.util.List;

public interface UserDao {

    public List<User> getUsers();
    public User getUser(int id);
    public User updateUser(User user);
    public User addUser(User user);//returned user will include the assigned id
    public void deleteUser(int id);
}
