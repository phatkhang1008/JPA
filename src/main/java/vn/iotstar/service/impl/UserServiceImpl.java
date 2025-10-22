package vn.iotstar.service.impl;

import vn.iotstar.Dao.IUserDao;
import vn.iotstar.Dao.impl.UserDaoImpl;
import vn.iotstar.entity.User;
import vn.iotstar.service.IUserService;

public class UserServiceImpl implements IUserService {

    private IUserDao userDao = new UserDaoImpl();

    @Override
    public User findByUsername(String username) {
        return userDao.findByUsername(username);
    }
    
    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public void insert(User user) {
        userDao.insert(user);
    }
    
    @Override
    public void saveResetToken(String email, String token, java.time.LocalDateTime expiry) {
        userDao.saveResetToken(email, token, expiry);
    }
    
    @Override
    public User findByResetToken(String token) {
    	return userDao.findByResetToken(token);
    }
    
    @Override
    public void updatePassword(User user, String newPassword) {
        userDao.updatePassword(user, newPassword);
    }
}
