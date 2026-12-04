package org.example.module07.dao;

import javafx.collections.ObservableList;
import org.example.module07.model.Customer;

public interface CustomerDAO {
    void addCustomer(Customer customer);
    ObservableList<Customer> findAllCustomers();
    void updateCustomer(Customer customer);
    void deleteCustomer(int id);
}
