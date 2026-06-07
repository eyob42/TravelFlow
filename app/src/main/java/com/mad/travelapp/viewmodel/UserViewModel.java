package com.mad.travelapp.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mad.travelapp.database.entities.User;
import com.mad.travelapp.repository.UserRepository;

public class UserViewModel extends AndroidViewModel {
    private final UserRepository repository;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);
    }

    public void insertUser(User user) { repository.insertUser(user); }
    public void updateUser(User user) { repository.updateUser(user); }
    public User login(String email, String password) { return repository.login(email, password); }
    public User getUserByEmail(String email) { return repository.getUserByEmail(email); }
    public LiveData<User> getUserById(int userId) { return repository.getUserById(userId); }
}
