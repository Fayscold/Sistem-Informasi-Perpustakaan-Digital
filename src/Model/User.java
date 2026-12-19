/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Asus
 */
public  abstract class User {
    private int idUser;
    private String nama;
    private String username;
    private String password;

    public User(int idUser, String nama, String username, String password) {
        if (idUser <= 0 || nama == null || nama.isBlank()
                || username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Data user tidak valid.");
        }

        this.idUser = idUser;
        this.nama = nama;
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }

    public abstract void tampilkanMenu();
}

