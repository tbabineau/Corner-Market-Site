package com.example.springboot;

import java.sql.*;

public class DBConnector{
    private static Connection connection = null;

    public static Connection connect(){
        if(connection != null){
            return connection;
        }
        else{
            try{
                connection = DriverManager.getConnection(Vault.URL, Vault.USER, Vault.PWD);
                return connection;
            }
            catch(SQLException e){
                System.out.println(e.getMessage());
                return null;
            }
        }
    }

    public static boolean close(){
        if(connection == null){
            return false; //No Connection was ever started
        }
        else{
            try{
                connection.close();
                return true;
            }
            catch(SQLException e){
                System.out.println(e.getMessage());
                return false;
            }
        }
    }

    public static MyDataDTO[] test(){
        try{
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM menu");
            ResultSet res = statement.executeQuery();
            int count = 0;
            while(res.next()){count++;}
            MyDataDTO data[] = new MyDataDTO[count];
            int i = 0;
            res.first();
            do{
                data[i] = new MyDataDTO(res.getString(2), res.getDouble(3), res.getString(4), res.getString(5));
                i++;
            }while(res.next());
            return data;
        }
        catch(SQLException e){
            return null;
        }
    }

}