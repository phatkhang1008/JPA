package vn.iotstar.Dao;
import vn.iotstar.entity.User;

public interface IUserDao {
    User findByUsername(String username);
    User findByEmail(String email);
    void insert(User user);
}
