package vn.iotstar.service;
import vn.iotstar.entity.User;

public interface IUserService {
    User findByUsername(String username);
    User findByEmail(String email);
    void insert(User user);
    void saveResetToken(String email, String token, java.time.LocalDateTime expiry);
    User findByResetToken(String token);
    void updatePassword(User user, String newPassword);
}
