/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

/**
 *
 * @author ASUS
 */
public class session {
     private static String userName, nama, email, status;

    public static String getUserName() {
        return userName;
    }

    public static void setUserName(String userName) {
        session.userName = userName;
    }

    public static String getNama() {
        return nama;
    }

    public static void setNama(String nama) {
        session.nama = nama;
    }

    public static String getEmail() {
        return email;
    }

    public static void setEmail(String email) {
        session.email = email;
    }

    public static String getStatus() {
        return status;
    }

    public static void setStatus(String status) {
        session.status = status;
    }
}
