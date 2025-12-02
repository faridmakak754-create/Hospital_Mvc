package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminDao 
{
	public static boolean save(Admin a) 
    {
        boolean f = false;
        try 
        {
            Connection conn = DBConnection.con();
            String sql = "INSERT INTO ADMINREGISTER(admin_name, admin_email, admin_phone, admin_password) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getAdmin_name());
            ps.setString(2, a.getAdmin_email());
            ps.setString(3, a.getAdmin_phone());
            ps.setString(4, a.getAdmin_password());
           
            if (ps.executeUpdate() == 1) f = true;

        }
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        return f;
    }

}