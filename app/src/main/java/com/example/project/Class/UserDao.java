package com.example.project.Class;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    long insert(UserEntity user);

    // ✅ Login
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity findByEmail(String email);

    // ✅ ดึง users ทั้งหมด
    @Query("SELECT * FROM users")
    List<UserEntity> getAllUsers();

    // ✅ ลบ user ตาม email
    @Query("DELETE FROM users WHERE email = :email")
    void deleteByEmail(String email);
    // ✅ ลบ user ทั้งหมด
    @Query("DELETE FROM users")
    void deleteAllUsers();
    // ✅ อัปเดต user
    @Query("UPDATE users SET username = :username, password = :password WHERE email = :email")
    void updateUser(String email, String username, String password);
    // ✅ อัปเดต email
    @Query("UPDATE users SET email = :newEmail WHERE email = :oldEmail")
    void updateEmail(String oldEmail, String newEmail);
    // ✅ อัปเดต password
    @Query("UPDATE users SET password = :newPassword WHERE email = :email")
    void updatePassword(String email, String newPassword);
    // ✅ อัปเดต username
    @Query("UPDATE users SET username = :newUsername WHERE email = :email")
    void updateUsername(String email, String newUsername);



}



