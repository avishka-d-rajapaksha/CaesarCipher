package com.mycompany.caesarcipher;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML private TextField keyField;
    @FXML private TextArea inputTextArea;
    @FXML private TextArea outputTextArea;
    @FXML private Label statusLabel;
    @FXML private Label inputCharCount;
    @FXML private Label outputCharCount;

    private final CipherService cipherService = new CipherService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        inputTextArea.textProperty().addListener((observable, oldValue, newValue) -> {
            inputCharCount.setText("Characters: " + newValue.length());
        });

        outputTextArea.textProperty().addListener((observable, oldValue, newValue) -> {
            outputCharCount.setText("Characters: " + newValue.length());
        });
    }

    @FXML
    void handleEncrypt(ActionEvent event) {
        try {
            String text = inputTextArea.getText();
            int key = getKey();
            String encryptedText = cipherService.encrypt(text, key);
            outputTextArea.setText(encryptedText);
            updateStatus("✅ Encrypted successfully!", false);
        } catch (NumberFormatException e) {
            updateStatus("❌ Error: Invalid key. Please enter a number.", true);
        } catch (Exception e) {
            updateStatus("❌ Error: " + e.getMessage(), true);
        }
    }

    @FXML
    void handleDecrypt(ActionEvent event) {
        try {
            String text = inputTextArea.getText();
            int key = getKey();
            String decryptedText = cipherService.decrypt(text, key);
            outputTextArea.setText(decryptedText);
            updateStatus("✅ Decrypted successfully!", false);
        } catch (NumberFormatException e) {
            updateStatus("❌ Error: Invalid key. Please enter a number.", true);
        } catch (Exception e) {
            updateStatus("❌ Error: " + e.getMessage(), true);
        }
    }

    @FXML
    void handleSwap(ActionEvent event) {
        String temp = inputTextArea.getText();
        inputTextArea.setText(outputTextArea.getText());
        outputTextArea.setText(temp);
        updateStatus("⇄ Text swapped!", false);
    }

    @FXML
    void handleClear(ActionEvent event) {
        inputTextArea.setText("");
        outputTextArea.setText("");
        keyField.setText("");
        updateStatus("Cleared all fields.", false);
    }

    @FXML
    void handleCopyInput(ActionEvent event) {
        copyToClipboard(inputTextArea.getText());
        updateStatus("Input text copied to clipboard.", false);
    }

    @FXML
    void handlePasteInput(ActionEvent event) {
        Clipboard clipboard = Clipboard.getSystemClipboard();
        if (clipboard.hasString()) {
            inputTextArea.setText(clipboard.getString());
            updateStatus("Text pasted from clipboard.", false);
        }
    }

    @FXML
    void handleCopyOutput(ActionEvent event) {
        copyToClipboard(outputTextArea.getText());
        updateStatus("Output text copied to clipboard.", false);
    }

    @FXML
    void handleSaveOutput(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Output Text");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        fileChooser.setInitialFileName("encrypted_message.txt");

        Stage stage = (Stage) statusLabel.getScene().getWindow();
        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try {
                Files.writeString(file.toPath(), outputTextArea.getText());
                updateStatus("✅ Output saved to file!", false);
            } catch (IOException e) {
                updateStatus("❌ Error: Could not save file.", true);
                e.printStackTrace();
            }
        }
    }

    private int getKey() throws NumberFormatException {
        if (keyField.getText().isEmpty()) {
            return 0; // Default key is 0
        }
        return Integer.parseInt(keyField.getText());
    }

    private void copyToClipboard(String text) {
        final Clipboard clipboard = Clipboard.getSystemClipboard();
        final ClipboardContent content = new ClipboardContent();
        content.putString(text);
        clipboard.setContent(content);
    }

    private void updateStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.getStyleClass().removeAll("status-success", "status-error");
        
        if (isError) {
            statusLabel.getStyleClass().add("status-error");
        } else {
            statusLabel.getStyleClass().add("status-success");
        }
    }
}