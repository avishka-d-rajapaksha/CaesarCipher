# Caesar Cipher Tool 🔐

A modern desktop application built with **Java** and **JavaFX** that allows users to encrypt and decrypt text using the classic Caesar Cipher algorithm.

## 🚀 Features

This is not just a basic console app; it is a full-featured GUI application.

### Core Functionality
* **Encryption & Decryption:** Instantly transform text using a numeric shift key (1-25).
* **Smart Logic:**
    * ✅ **Preserves Case:** Uppercase remains Uppercase, lowercase remains lowercase.
    * ✅ **Ignores Symbols:** Numbers, punctuation, and spaces are left untouched.
    * ✅ **Key Normalization:** Automatically handles large keys or negative numbers.

### User Interface (GUI) Features
* **Clipboard Integration:** * Copy input/output with one click.
    * Paste directly from your clipboard.
* **File Export:** Save your encrypted results directly to a `.txt` file.
* **Live Statistics:** Real-time character counting for input and output.
* **Quick Swap:** Instantly move output text to the input field to reverse the process.
* **Status Feedback:** Visual success/error messages (e.g., "✅ Encrypted successfully!").

## 🛠️ Technologies Used

* **Language:** Java 17+
* **UI Framework:** JavaFX (FXML)
* **Styling:** CSS
* **Architecture:** MVC (Model-View-Controller)

## 📂 Project Structure

```text
com.mycompany.caesarcipher
├── CipherService.java    # Core Logic: Math and String manipulation
├── MainController.java   # Event Handling: Button clicks, File I/O, Clipboard
├── MainApp.java          # Entry point: Launches the JavaFX stage
├── MainView.fxml         # UI Layout: Defined in XML
└── styles.css            # Styling: Custom look and feel

📸 How to Use
Enter Text: Type or paste your message into the top box.

Set Key: Enter a number (shift value) in the "Shift Key" box (e.g., 3).

Action:

Click 🔒 Encrypt to scramble the message.

Click 🔓 Decrypt to reveal the original message.

Export: Click "Save" to download the result as a text file.

💡 How the Algorithm Works
The app uses modular arithmetic to shift characters: shiftedChar = (char) (((ch - base + shift) % 26) + base);

A shifted by 1 becomes B.

Z shifted by 1 wraps around to A.

Created by Avishka D. Rajapaksha


