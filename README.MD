# Multi-Framework Java Calculator

A professional demonstration of **Layered Architecture** in Java, featuring a functional addition calculator implemented across three different GUI frameworks: **AWT, Swing, and JavaFX**.

---

## 🚀 Features
- **Cross-Framework UI:** The same business logic powers three distinct interfaces simultaneously.
- **Layered Architecture:** Strict separation between the Data Transfer Object (DTO), Controller, and View layers.
- **Robust Logic:** Includes input validation and error handling for non-numeric entries.
- **Modern Build System:** Fully configured with **Gradle 9.2** and optimized for **Java 25**.

---

## 🏗 Architecture
The project follows the **Separation of Concerns** principle:

1. **DTO Layer (`OuterClass.InnerConfig`)**: A static nested class that handles the core mathematical operations. It is completely framework-agnostic.
2. **Controller Layer (`UiController`)**: Bridges the UI components with the logic. It manages event listeners (`ActionListener` for AWT/Swing and `EventHandler` for JavaFX).
3. **View Layer (`Main`)**: The entry point that orchestrates the lifecycle of all three windows.

> **Note:** We use `SwingUtilities.invokeLater` to ensure thread safety when running AWT/Swing alongside the JavaFX Application Thread.

---

## 🛠 Tech Stack
- **Language:** Java 25
- **Build Tool:** Gradle 9.2
- **GUI Libraries:**
    - **JavaFX 23** (Modern UI)
    - **Swing** (Classic Desktop API)
    - **AWT** (Legacy Abstract Window Toolkit)

---

## 📂 Project Structure
```text
src/main/java/uz/aut/PackagesAndLabels/
├── Main.java                # Entry point & Window Management
├── controller/
│   └── UiController.java    # UI logic & Event Handling
└── dto/
    └── OuterClass.java      # Calculation logic (Nested InnerConfig)