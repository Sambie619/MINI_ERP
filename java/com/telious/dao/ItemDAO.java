package com.telious.dao;

import com.telious.beans.Item;
import java.sql.*;
import java.util.ArrayList;

public class ItemDAO {

    public static boolean getItem(Item item) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM item WHERE item_name=? AND item_price=?")) {

            pst.setString(1, item.getItemName());
            pst.setFloat(2, item.getItemPrice());

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                flag = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static boolean insertItem(Item item) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "INSERT INTO item(item_name, item_price) VALUES (?, ?)")) {

            pst.setString(1, item.getItemName());
            pst.setFloat(2, item.getItemPrice());

            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static ArrayList<Item> listItems() {
        ArrayList<Item> items = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT * FROM item");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Item i = new Item();
                i.setItemId(rs.getInt(1));
                i.setItemName(rs.getString(2));
                i.setItemPrice(rs.getFloat(3));
                items.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public static ArrayList<Item> getItemDetails(Item item) {
        ArrayList<Item> items = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM item WHERE item_id=?")) {

            pst.setInt(1, item.getItemId());
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Item i = new Item();
                i.setItemId(rs.getInt(1));
                i.setItemName(rs.getString(2));
                i.setItemPrice(rs.getFloat(3));
                items.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public static boolean updateItem(Item item) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "UPDATE item SET item_name=?, item_price=? WHERE item_id=?")) {

            pst.setString(1, item.getItemName());
            pst.setFloat(2, item.getItemPrice());
            pst.setInt(3, item.getItemId());

            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static boolean deleteItem(Item item) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "DELETE FROM item WHERE item_id=?")) {

            pst.setInt(1, item.getItemId());
            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }
}