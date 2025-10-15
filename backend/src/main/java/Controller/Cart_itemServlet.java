package Controller;

import Db_base.DBConnection;
import Model.Cart_item;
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
@WebServlet("/cart_item")
public class Cart_itemServlet extends HttpServlet {
    Gson gson=new Gson();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        String sql="INSERT INTO cart_item( item_id, cart_quantity) VALUES (?,?)";
        Cart_item cartitem=gson.fromJson(request.getReader(),Cart_item.class);

        try(Connection connection= DBConnection.getConnection();
            PreparedStatement preparedstatement=connection.prepareStatement(sql);
            ){
            //preparedstatement.setInt(1,cartitem.getCart_id());
            preparedstatement.setInt(1,cartitem.getItem_id());
            preparedstatement.setInt(2,cartitem.getCart_quantity());
            int rows=preparedstatement.executeUpdate();

            if(rows>0){
                response.getWriter().write("Success");
                response.getWriter().write(gson.toJson(cartitem));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        List<Cart_item> cartitem=new ArrayList<>();

        String sql="SELECT * FROM cart_item";

        try(Connection connection= DBConnection.getConnection();
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(sql);
            ){
              while (resultSet.next()) {
                  Cart_item cartitem1=new Cart_item();
                  cartitem1.setCart_id(resultSet.getInt("cart_id"));
                  cartitem1.setItem_id(resultSet.getInt("item_id"));
                  cartitem1.setCart_quantity(resultSet.getInt("cart_quantity"));
                  cartitem.add(cartitem1);

              }
            String Gson=gson.toJson(cartitem);
            response.getWriter().write(Gson);

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}