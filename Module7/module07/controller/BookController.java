package org.example.module07.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.module07.model.Book;
import org.example.module07.service.BookService;

public class BookController {

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField priceField;
    @FXML private TextField stockField;

    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleColumn;
    @FXML private TableColumn<Book, String> authorColumn;
    @FXML private TableColumn<Book, Double> priceColumn;
    @FXML private TableColumn<Book, Integer> stockColumn;

    private final BookService bookService = new BookService();

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));

        bookTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldBook, selectedBook) -> {
                    if (selectedBook != null) {
                        titleField.setText(selectedBook.getTitle());
                        authorField.setText(selectedBook.getAuthor());
                        priceField.setText(String.valueOf(selectedBook.getPrice()));
                        stockField.setText(String.valueOf(selectedBook.getStock()));
                    }
                }
        );

        loadBooks();
    }

    private void loadBooks() {
        bookTable.setItems(bookService.findAllBooks());
    }

    private Book readForm(int bookId) {
        try {
            return new Book(
                    bookId,
                    titleField.getText(),
                    authorField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(stockField.getText().trim())
            );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Price must be a number and stock must be a whole number.");
        }
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        priceField.clear();
        stockField.clear();
        bookTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddBook() {
        try {
            bookService.addBook(readForm(0));
            loadBooks();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleEditBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selection Error", "Please select a book from the table to edit.");
            return;
        }

        try {
            bookService.updateBook(readForm(selected.getBookId()));
            loadBooks();
            clearFields();
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Selection Error", "Please select a book from the table to delete.");
            return;
        }

        bookService.deleteBook(selected.getBookId());
        loadBooks();
        clearFields();
    }
}