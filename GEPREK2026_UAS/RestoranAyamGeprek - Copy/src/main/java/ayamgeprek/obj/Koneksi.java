package ayamgeprek.obj;

import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class Koneksi {

    public static Connection getKoneksi() { 
    // isi kode koneksi Anda

        try {
            MysqlDataSource M = new MysqlDataSource();
            M.setServerName("localhost");
            M.setDatabaseName("ayam_geprek_db");
            M.setUser("root");
            M.setPassword("");
            M.setPort(3306);
            M.setServerTimezone("Asia/Jakarta");

            Connection C = M.getConnection();
            System.out.println("Koneksi berhasil!");
            return C;
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
