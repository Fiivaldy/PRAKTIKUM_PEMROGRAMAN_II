package org.example.module07.dao;

import javafx.collections.ObservableList;
import org.example.module07.model.Sale;

public interface SaleDAO {
    void addSale(Sale sale);
    ObservableList<Sale> findAllSales();
    void updateSale(Sale sale);
    void deleteSale(int saleId);
}