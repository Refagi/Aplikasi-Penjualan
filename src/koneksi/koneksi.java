/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;
import java.sql.*;

/**
 *
 * @author refagi
 */
public class koneksi {
    private Connection koneksi;
    public Connection connect(){
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      System.out.println("Berhasil connect db");
    } catch(ClassNotFoundException ex) {
      System.out.println("Gagal connect db");
    }
    String url = "jdbc:mysql://127.0.0.1:3307/penjualan?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true";
    try {
      koneksi = DriverManager.getConnection(url, "root", "brongz");
      System.out.println("Berhasil connect db");
    } catch (SQLException ex) {
      System.out.println("Gagal connect db " + ex);
    }
    return koneksi;
    }
}

