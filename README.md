# File Size Calculator

A sleek Java Swing application to calculate file size and document statistics.

## Features

- **File Selection**: Support for `.txt`, `.pdf`, and `.md` files.
- **Detailed Stats**:
  - File Size (formatted to KB/MB/GB)
  - Word Count
  - Character Count
  - Longest Word identification
  - Average Word Length calculation
- **Premium UI**: Modern layout with stat cards, progress indicators, and a clean color palette.
- **Async Processing**: Uses `SwingWorker` to ensure the UI remains responsive during analysis.

## How to Run

1. Ensure you have Java (JDK) installed.
2. Compile the application:
   ```bash
   javac DocumentAnalyzer.java
   ```
3. Run the application:
   ```bash
   java DocumentAnalyzer
   ```
