package Controller;

import Db_base.DBConnection;
import Model.Add_item;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/add_item")
public class Add_itemServlet extends HttpServlet {
    Gson gson=new Gson();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Add_item additem=gson.fromJson(request.getReader(),Add_item.class);

        String sql="INSERT INTO add_item(item_name,quantity,price,offer) VALUES (?,?,?,?)";

        try(Connection connection= DBConnection.getConnection();
            PreparedStatement preparedstatement=connection.prepareStatement(sql);){

            preparedstatement.setString(1,additem.getItem_name());
            preparedstatement.setInt(2,additem.getQuantity());
            preparedstatement.setDouble(3,additem.getPrice());
            preparedstatement.setBoolean(4,additem.getOffer());

            int rows=preparedstatement.executeUpdate();
            if(rows>0){
                response.getWriter().write("{\"status\":\"success\"}");
                response.getWriter().write(gson.toJson(additem));

            }else{
                response.getWriter().write("fail");
            }
        }catch (Exception e){
            e.printStackTrace();
        }


    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        List<Add_item> additem=new ArrayList<>();
        String sql="select * from add_item";

        try(
                Connection connection= DBConnection.getConnection();
                Statement statement=connection.createStatement();
                ResultSet resultSet=statement.executeQuery(sql);
                ){
            while(resultSet.next()){
                Add_item additem1=new Add_item();
                additem1.setItem_id(resultSet.getInt("item_id"));
                additem1.setItem_name(resultSet.getString("item_name"));
                additem1.setQuantity(resultSet.getInt("quantity"));
                additem1.setPrice(resultSet.getDouble("price"));
                additem1.setOffer(resultSet.getBoolean("offer"));
                additem.add(additem1);

            }
            String Gson=gson.toJson(additem);
            response.getWriter().write(Gson);

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}
