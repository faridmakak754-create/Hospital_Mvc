package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientDao 
{
	public static boolean save(Patient p) 
    {
        boolean f = false;
        try 
        {
            Connection conn = DBConnection.con();
            String sql = "INSERT INTO PATIENTREGISTER(name, address, age) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setString(2, p.getAddress());
            ps.setString(3, p.getAge());
           
            if (ps.executeUpdate() == 1) f = true;

        }
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        return f;
    }

}