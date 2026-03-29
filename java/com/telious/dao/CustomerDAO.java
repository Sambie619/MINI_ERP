package com.telious.dao;

import com.telious.beans.Customer;
import java.sql.*;
import java.util.ArrayList;

public class CustomerDAO {

    public static boolean insertCustomer(Customer customer) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "INSERT INTO customer(cust_name, cust_address) VALUES (?, ?)")) {

            pst.setString(1, customer.getCustName());
            pst.setString(2, customer.getCustAddress());

            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static boolean getCustomer(Customer customer) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM customer WHERE cust_name=? AND cust_address=?")) {

            pst.setString(1, customer.getCustName());
            pst.setString(2, customer.getCustAddress());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                flag = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static ArrayList<Customer> listCustomer() {
        ArrayList<Customer> customers = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT * FROM customer");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Customer c = new Customer();
                c.setCustId(rs.getInt(1));
                c.setCustName(rs.getString(2));
                c.setCustAddress(rs.getString(3));
                customers.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customers;
    }

    public static ArrayList<Customer> getCustomerDetails(Customer customer) {
        ArrayList<Customer> customers = new ArrayList<>();

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM customer WHERE cust_id=?")) {

            pst.setInt(1, customer.getCustId());
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Customer c = new Customer();
                c.setCustId(rs.getInt(1));
                c.setCustName(rs.getString(2));
                c.setCustAddress(rs.getString(3));
                customers.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customers;
    }

    public static boolean updateCustomer(Customer customer) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "UPDATE customer SET cust_name=?, cust_address=? WHERE cust_id=?")) {

            pst.setString(1, customer.getCustName());
            pst.setString(2, customer.getCustAddress());
            pst.setInt(3, customer.getCustId());

            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }

    public static boolean deleteCustomer(Customer customer) {
        boolean flag = false;

        try (Connection con = DBDAO.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "DELETE FROM customer WHERE cust_id=?")) {

            pst.setInt(1, customer.getCustId());
            pst.executeUpdate();
            flag = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return flag;
    }
}