package sample.my_project_uvt;

import sample.my_project_uvt.Database.MySQLSettings;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class MySqlPassengers implements test{


    private MySQLSettings settings;

    public MySqlPassengers(MySQLSettings settings) {
        this.settings = settings;
        testConnection();
        defaultTables();
    }

    public abstract void defaultTables();

    public boolean exists(String sql) {
        ResultSet rs = null;
        Connection con = null;
        PreparedStatement ps = null;
        boolean b = false;
        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                b = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return b;
    }

    public String getString(String str, String sql) {
        ResultSet rs = null;
        Connection con = null;
        PreparedStatement ps = null;
        String s = null;
        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                s = rs.getString(str);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return s;
    }

    public int getInt(String str, String sql) {
        ResultSet rs = null;
        Connection con = null;
        PreparedStatement ps = null;
        int s = 0;
        try {
            con = getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                s = rs.getInt(str);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return s;
    }

    private Connection getConnection() {
        Connection con = null;

        try {
            con = DriverManager.getConnection("jdbc:mysql://" + settings.getHost() + ":" + settings.getPort() + "/" + settings.getDatabase() + "?useSSL=false", settings.getUser(), settings.getPassword());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return con;
    }

    public void execute(String qry) {
        Connection con = null;
        PreparedStatement p = null;

        con = getConnection();
        try {
            p = con.prepareStatement(qry);
            p.execute();
        } catch (SQLException e) {
            System.err.println("Error executing SQL(" + qry + ") " + e.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (p != null) {
                    p.close();
                }
            } catch (Exception ignored) {

            }
        }
    }
    @Override
    public void testConnection() {
        boolean using_password = true;
        if (settings.getPassword().equalsIgnoreCase("") || settings.getPassword() == null) using_password = false;
        System.out.println("Checking the connection to database('" + settings.getDatabase() + "') hosted as '" + settings.getUser() + "@" + settings.getHost() + ":" + settings.getPort() + "' using password: " + (using_password ? "YES" : "NO"));
        try {
            DriverManager.getConnection("jdbc:mysql://" + settings.getHost() + ":" + settings.getPort() + "/" + settings.getDatabase() + "?useSSL=false", settings.getUser(), settings.getPassword());
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.err.println("An error occurred trying connecting to database! " + e.getMessage());
        }

    }

    public String getPrefix() {
        return settings.getPrefix();
    }



    public List<passengers> getDataUser() {

        List<passengers> passengers = new ArrayList<>();
        ResultSet rs = null;
        Connection con = null;
        PreparedStatement ps = null;
        int s = 0;
        try {
            con = getConnection();
            ps = con.prepareStatement("SELECT * FROM `passengers`;");
            rs = ps.executeQuery();

            while (rs.next()) {
                //s = rs.getInt(str);
                passengers.add(new passengers(rs.getInt("ID"),rs.getString("NAME"),rs.getString("EMAIL"),rs.getString("FLIGHT_ID"),rs.getString("PHONE")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return passengers;


    }



}
