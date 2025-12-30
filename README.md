# Selenium sample (Java + Selenium + WebDriverManager)

Quick scaffold to run a small Selenium example on Windows.

Prerequisites
- Java 17+ installed and `java` on PATH
- Maven installed (optional; IDEs can run the class)
- Chrome browser installed (or change to another browser)

Run locally (Maven):
```bash
mvn compile exec:java -Dexec.mainClass="SeleniumHello"
```

Notes
- The project uses WebDriverManager to download the appropriate ChromeDriver.
- For CI or headless runs, add `ChromeOptions` and enable headless mode.
