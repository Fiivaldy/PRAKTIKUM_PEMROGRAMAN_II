package org.example.module07.service;

import javafx.collections.ObservableList;
import org.example.module07.dao.SaleDAO;
import org.example.module07.dao.impl.SaleDAOImpl;
import org.example.module07.model.Sale;

public class SaleService {
    private final SaleDAO saleDao = new SaleDAOImpl();

    public void addSale(Sale sale) {
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales() {
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale) {
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int saleId) {
        saleDao.deleteSale(saleId);
    }

    private void validateSale(Sale sale) {
        if (sale.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        if (sale.getSaleDate() == null) {
            throw new IllegalArgumentException("Please choose a date.");
        }
    }
}