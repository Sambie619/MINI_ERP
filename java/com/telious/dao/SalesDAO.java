package com.telious.dao;

import com.telious.beans.Sales;
import java.sql.*;
import java.util.ArrayList;

public class SalesDAO {

    public static ArrayList<Sales> retrieveCustomer() {
        ArrayList<Sales> list = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT cust_id, cust_name FROM customer");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Sales s = new Sales();
                s.setCustId(rs.getInt(1));
                s.setCustName(rs.getString(2));
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static ArrayList<Sales> retrieveItem() {
        ArrayList<Sales> list = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT item_id, item_name, item_price FROM item");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Sales s = new Sales();
                s.setItemId(rs.getInt(1));
                s.setItemName(rs.getString(2));
                s.setItemPrice(rs.getFloat(3));
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static float getPrice(Sales order) {
        float price = 0;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT item_price FROM item WHERE item_id=?")) {

            pst.setInt(1, order.getItemId());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                price = rs.getFloat(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return price;
    }

    public static boolean insertOrder(Sales order) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "INSERT INTO sales(cust_id,item_id,sa_date,quantity,total) VALUES (?,?,?,?,?)")) {

            pst.setInt(1, order.getCustId());
            pst.setInt(2, order.getItemId());
            pst.setString(3, order.getSalesDate());
            pst.setInt(4, order.getQuantity());
            pst.setFloat(5, order.getTotal());

            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static ArrayList<Sales> getAllOrderDetails() {
        ArrayList<Sales> list = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT s.sa_id,s.cust_id,c.cust_name,s.item_id,i.item_name,i.item_price," +
                             "s.sa_date,s.quantity,s.total " +
                             "FROM sales s JOIN customer c ON s.cust_id=c.cust_id " +
                             "JOIN item i ON s.item_id=i.item_id ORDER BY s.sa_id DESC");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Sales s = new Sales();
                s.setSalesId(rs.getInt(1));
                s.setCustId(rs.getInt(2));
                s.setCustName(rs.getString(3));
                s.setItemId(rs.getInt(4));
                s.setItemName(rs.getString(5));
                s.setItemPrice(rs.getFloat(6));
                s.setSalesDate(rs.getString(7));
                s.setQuantity(rs.getInt(8));
                s.setTotal(rs.getFloat(9));
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static boolean deleteOrder(Sales order) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "DELETE FROM sales WHERE sa_id=?")) {

            pst.setInt(1, order.getSalesId());
            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }
}