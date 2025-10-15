package Controller;

import Db_base.DBConnection;
import Model.Add_item;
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
import java.util.*;

@WebServlet("/calculate")
public class CalculationServlet extends HttpServlet {
    private final Gson gson=new Gson();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");

        try(Connection connection= DBConnection.getConnection()){
          Map<Integer, Add_item> itemMap=new HashMap<>();
          String sql="select * from add_item";
          try(Statement statement=connection.createStatement();
              ResultSet resultSet=statement.executeQuery(sql)){
              while (resultSet.next()){
                  Add_item item=new Add_item();
                  item.setItem_id(resultSet.getInt("item_id"));
                  item.setItem_name(resultSet.getString("item_name"));
                  item.setQuantity(resultSet.getInt("quantity"));
                  item.setPrice(resultSet.getInt("price"));
                  item.setOffer(resultSet.getBoolean("offer"));
                  itemMap.put(item.getItem_id(),item);

              }
          }


            List<Cart_item> cartItems=new ArrayList<>();
            String sqlCart="select * from cart_item";
            try(Statement statement=connection.createStatement();
                ResultSet resultSet=statement.executeQuery(sqlCart)){
                while (resultSet.next()){
                    Cart_item cartItem=new Cart_item();
                    cartItem.setCart_id(resultSet.getInt("cart_id"));
                    cartItem.setItem_id(resultSet.getInt("item_id"));
                    cartItem.setCart_quantity(resultSet.getInt("cart_quantity"));
                    cartItems.add(cartItem);


                }

            }

            double total=0.0;
            List<Map<String,Object>> list=new ArrayList<>();

            for(Cart_item cartItem:cartItems){
                Add_item addItem=itemMap.get(cartItem.getItem_id());
                if(addItem==null) continue;

                int cartQuty=cartItem.getCart_quantity();
                int chargeQty=addItem.getOffer()? (cartQuty/2)+(cartQuty%2):cartQuty;
                double itemTotal=addItem.getPrice()*chargeQty;

                Map<String,Object> row=new LinkedHashMap<>();
                row.put("item_id",addItem.getItem_id());
                row.put("item_name",addItem.getItem_name());
                row.put("cart_quantity",cartQuty);
                row.put("offer_applied",addItem.getOffer());
                row.put("charge_quantity",chargeQty);
                row.put("item_price", addItem.getPrice());
                row.put("item_total",itemTotal);

                list.add(row);
                total+=itemTotal;

                String insertsql1="INSERT INTO items(item_id,item_name,cart_quantity,offer_applied,charge_quantity,item_price,item_total) VALUES(?,?,?,?,?,?,?)";
                try(PreparedStatement preparedStatement=connection.prepareStatement(insertsql1)){
                    preparedStatement.setInt(1, addItem.getItem_id());
                    preparedStatement.setString(2, addItem.getItem_name());
                    preparedStatement.setInt(3, cartQuty);
                    preparedStatement.setBoolean(4, addItem.getOffer());
                    preparedStatement.setInt(5, chargeQty);
                    preparedStatement.setDouble(6, addItem.getPrice());
                    preparedStatement.setDouble(7, itemTotal);
                    preparedStatement.executeUpdate();


                }


            }

            double totalDiscount=total>5000? total*0.10:0;
            double totalAfterDiscount=total-totalDiscount;
            double tax=totalAfterDiscount*0.15;
            double grandTotal=totalAfterDiscount+tax;

            String insertSql = "INSERT INTO summery (total_amount, total_discount, total_after_discount, tax, grand_total) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(insertSql)) {
                ps.setDouble(1, total);
                ps.setDouble(2, totalDiscount);
                ps.setDouble(3, totalAfterDiscount);
                ps.setDouble(4, tax);
                ps.setDouble(5, grandTotal);
                ps.executeUpdate();
            }


            Map<String, Object> result = new LinkedHashMap<>();
            result.put("items", list);
            result.put("total_amount", total);
            result.put("total_discount", totalDiscount);
            result.put("total_after_discount", totalAfterDiscount);
            result.put("tax", tax);
            result.put("grand_total", grandTotal);

            String json = gson.toJson(result);
            response.getWriter().write(json);

        }catch(Exception e){
            e.printStackTrace();
            response.setStatus(500);
            response.getWriter().print(gson.toJson("error"));
        }
    }
}