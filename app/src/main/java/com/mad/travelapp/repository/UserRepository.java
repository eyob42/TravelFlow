package com.mad.travelapp.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.mad.travelapp.database.TravelDatabase;
import com.mad.travelapp.database.dao.UserDao;
import com.mad.travelapp.database.entities.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class UserRepository {
    private UserDao userDao;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    public UserRepository(Application application) {
        TravelDatabase db = TravelDatabase.getInstance(application);
        userDao = db.userDao();
    }

    public void insertUser(User user) {
        executor.execute(() -> userDao.insert(user));
    }

    public void updateUser(User user) {
        executor.execute(() -> userDao.update(user));
    }

    public User login(String email, String password) {
        try {
            Future<User> future = executor.submit(() -> userDao.login(email, password));
            return future.get();
        } catch (Exception e) {
            return null;
        }
    }

    public User getUserByEmail(String email) {
        try {
            Future<User> future = executor.submit(() -> userDao.getUserByEmail(email));
            return future.get();
        } catch (Exception e) {
            return null;
        }
    }

    public LiveData<User> getUserById(int userId) {
        return userDao.getUserById(userId);
    }
}
