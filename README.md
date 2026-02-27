# Selenium POM Framework

A professional **Selenium WebDriver automation framework** built using the **Page Object Model (POM)** design pattern with Java and TestNG.

## 🛠️ Tech Stack
- **Language:** Java
- **Automation Tool:** Selenium WebDriver 4.x
- **Test Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)

## 📁 Project Structure
```
SeleniumPOMFramework/
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   ├── HomePage.java
│   │   │   └── SearchPage.java
│   │   └── utils/
│   │       └── BrowserSetup.java
│   └── test/java/
│       └── tests/
│           ├── LoginTest.java
│           └── SearchTest.java
├── testng.xml
├── pom.xml
└── README.md
```

## ✅ Test Scenarios Covered
### Login Tests
- Valid login with correct credentials
- Invalid login with wrong credentials
- Blank field validation

### Search Tests
- Valid search returns results
- Invalid search shows no results message

## ▶️ How to Run
1. Clone this repository
2. Open in Eclipse or IntelliJ
3. Run `mvn test` or right-click `testng.xml` → Run As TestNG Suite

## 👨‍💻 Author
**Nagesh V** — Software Test Engineer  
📧 nageshvkarna@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/nagesh-v-21b8b0391/)
