package com.crudoperator;
import java.sql.*;

public class CreateStudent   {
    public static void main(String[] args) {
        try (Connection con = CreateDbconnection.getConnection()) {
          //  String query = "INSERT INTO student (name, id,marks,branch) VALUES (?, ?,?,?)";
            PreparedStatement ps = con.prepareStatement("insert into student values(?,'?',?,'?')");
            ps.setString(1, "Ravi");
            ps.setInt(2, 22);
            ps.setInt(3, 100);
            ps.setString(4, "c.s.c");
            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
