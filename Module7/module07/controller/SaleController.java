package org.example.module07.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import org.example.module07.model.Book;
import org.example.module07.model.Customer;
import org.example.module07.model.Sale;
import org.example.module07.service.BookService;
import org.example.module07.service.CustomerService;
import org.example.module07.service.SaleService;

import java.time.LocalDate;
import java.util.function.Function;

public class SaleController {

    @FXML private TextField quantityField;
    @FXML private Label totalPriceLabel;
    @FXML private DatePicker saleDatePicker;
    @FXML private ComboBox<Book> bookComboBox;
    @FXML private ComboBox<Customer> customerComboBox;

    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> priceColumn;
    @FXML private TableColumn<Sale, Double> totalPriceColumn;
    @FXML private TableColumn<Sale, LocalDate> dateColumn;
    @FXML private TableColumn<Sale, String> bookColumn;
    @FXML private TableColumn<Sale, String> emailColumn;

    private final SaleService saleService = new SaleService();
    private final BookService bookService = new BookService();
    private final CustomerService customerService = new CustomerService();

    @FXML
    public void initialize() {
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("customerEmail"));

        bookComboBox.setConverter(displayAs(Book::getTitle));
        customerComboBox.setConverter(displayAs(Customer::getName));

        quantityField.textProperty().addListener((obs, oldValue, newValue) -> updateTotalPrice());
        bookComboBox.valueProperty().addListener((obs, oldValue, newValue) -> updateTotalPrice());

        saleTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSale, selectedSale) -> {
                    if (selectedSale != null) {
                        showSale(selectedSale);
                    }
                }
        );

        refreshData();
    }

    public void refreshData() {
        bookComboBox.setItems(bookService.findAllBooks());
        customerComboBox.setItems(customerService.findAllCustomers());
        loadSales();
        clearFields();
    }

    private void loadSales() {
        saleTable.setItems(saleService.findAllSales());
    }

    private <T> StringConverter<T> displayAs(Function<T, String> text) {
        return new StringConverter<T>() {
            @Override
            public String toString(T item) {
                return item == null ? "" : text.apply(item);
            }

            @Override
            public T fromString(String value) {
                return null;
            }
        };
    }

    private void showSale(Sale sale) {
        quantityField.setText(String.valueOf(sale.getQuantity()));
        saleDatePicker.setValue(sale.getSaleDate());

        bookComboBox.setValue(bookComboBox.getItems().stream()
                .filter(book -> book.getBookId() == sale.getBookId())
                .findFirst()
                .orElse(null));

        customerComboBox.setValue(customerComboBox.getItems().stream()
                .filter(customer -> customer.getCustomerId() == sale.getCustomerId())
                .findFirst()
                .orElse(null));

        updateTotalPrice();
    }

    private double currentPrice(Book book) {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();

        if (selected != null && selected.getBookId() == book.getBookId()) {
            return selected.getPrice();
        }
        return book.getPrice();
    }

    private void updateTotalPrice() {
        Book book = bookComboBox.getValue();
        double total = 0;

        if (book != null) {
            try {
                int quantity = Integer.parseInt(quantityField.getText().trim());
                if (quantity > 0) {
                    total = currentPrice(book) * quantity;
                }
            } catch (NumberFormatException e) {
            }
        }

        totalPriceLabel.setText(String.valueOf(total));
    }

    private Sale readForm(int saleId) {
        Book book = bookComboBox.getValue();
        Customer customer = customerComboBox.getValue();

        if (book == null || customer == null) {
            throw new IllegalArgumentException("Please choose a book and a customer.");
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Quantity must be a whole number.");
        }

        return new Sale(
                saleId,
                book.getBookId(),
                customer.getCustomerId(),
                quantity,
                currentPrice(book),
                saleDatePicker.getValue(),
                book.getTitle(),
                customer.getEmail()
        );
    }

    private void clearFields() {
        saleTable.getSelectionModel().clearSelection();
        quantityField.clear();
        saleDatePicker.setValue(null);
        bookComboBox.setValue(null);
        customerComboBox.setValue(null);
        totalPriceLabel.setText("0.0");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddSale() {
        try {
            saleTable.getSelectionModel().clearSelection();
            updateTotalPrice();

            saleService.addSale(readForm(0));
            loadSales();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to edit.");
            return;
        }

        try {
            saleService.updateSale(readForm(selected.getSaleId()));
            loadSales();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete.");
            return;
        }

        saleService.deleteSale(selected.getSaleId());
        loadSales();
        clearFields();
    }
}