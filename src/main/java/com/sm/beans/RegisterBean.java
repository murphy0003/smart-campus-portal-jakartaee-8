package com.sm.beans;

import com.sm.dao.UserDao;
import com.sm.model.User;
import com.sm.model.RegisterData;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.Transactional;
import javax.security.enterprise.identitystore.Pbkdf2PasswordHash;

@Named("register")
@RequestScoped
public class RegisterBean {

    private RegisterData userData = new RegisterData();

    public RegisterData getUserData() {
        return userData;
    }

    @Inject
    private UserDao userDao;
    @Inject
    private Pbkdf2PasswordHash passwordHash;

    @Transactional
    public String register() {
        String hashedPassword = passwordHash.generate(userData.getPassword().toCharArray());
        User newuser = User.build(
                userData.getUsername(),
                userData.getEmail(),
                hashedPassword,
                userData.getRole()
        );
        userDao.create(newuser);
        return "login.xhtml?faces-redirect=true";
    }

}
