# QR Generator

A modern, user-friendly QR Code Generator built with **Java and Spring Boot**. Create customized QR codes for text, websites, email, phone numbers, SMS, video calls, events, and contact information — all in one place.

## 🚀 Features

QR Generator supports 8 types of QR codes:

| QR Type | Description |
|---|---|
| **Text QR** | Convert plain text and messages into QR codes. |
| **URL QR** | Generate QR codes for website links. |
| **Email QR** | Create QR codes with email addresses and subject details. |
| **Phone QR** | Share phone numbers through QR codes. |
| **SMS QR** | Generate QR codes containing phone numbers and messages. |
| **Video Call QR** | Share video meeting links through QR codes. |
| **Event QR** | Create QR codes containing event details, dates, times, and locations. |
| **Smart Contact** | Share contact information using vCard QR codes. |

### Additional Features

- Simple and attractive user interface.
- Fast QR code generation.
- Download generated QR codes as PNG images.
- Supports text, special characters, and Unicode.
- Contact QR codes compatible with supported Android and iPhone scanners.
- Responsive design for desktop and mobile devices.

## 🛠️ Technologies Used

- **Java 21** – Core programming language.
- **Spring Boot** – Backend application framework.
- **Maven** – Project build and dependency management.
- **ZXing** – QR code generation and decoding.
- **Thymeleaf** – Server-side HTML rendering.
- **HTML5 & CSS3** – Frontend structure and styling.
- **JavaScript** – Frontend interactions.

## 📋 Prerequisites

Before running this project, make sure you have:

- Java JDK 21
- Git
- A web browser

**Note:** Maven is included through the Maven Wrapper (`mvnw`), so you do not need to install Maven separately.

## 💻 Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/anunaik184-afk/QR_CODE-generator.git
```

### 2. Open the Project Folder

```bash
cd QR_CODE-generator
```

### 3. Build the Project

**Windows PowerShell:**

```powershell
.\mvnw.cmd clean package -DskipTests
```

### 4. Run the Application

```powershell
java -jar target\qrcode-generator-2.0.2.jar --server.port=8081
```

### 5. Open in Your Browser

Visit:

```text
http://localhost:8081
```

Your QR Generator application is now running!

## 📱 How to Use

1. Open the QR Generator website.
2. Select the type of QR code you want to create.
3. Enter the required information.
4. Click the Generate QR Code button.
5. View your generated QR code.
6. Click the Download button to save it as a PNG image.
7. Scan the downloaded QR code using a compatible smartphone.

## 📂 Project Structure

```text
QR_CODE-generator/
│
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── de/ksbrwsk/qrcode/
│   │   │       ├── config/
│   │   │       ├── model/
│   │   │       ├── service/
│   │   │       ├── web/
│   │   │       └── QrCodeApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
├── Dockerfile
└── README.md
```

## 🎯 Project Objective

The main objective of QR Generator is to provide a simple and convenient platform for generating different types of QR codes. It helps users quickly share information digitally without manually typing long details.

## 🔮 Future Enhancements

- Custom QR code colors and designs.
- Add logos to QR codes.
- QR code scanning functionality.
- Generation history.
- More QR code formats.

## 👨‍💻 Developer

**Anu Naik**

GitHub: [anunaik184-afk](https://github.com/anunaik184-afk)

## 📄 License

This project is intended for educational and learning purposes.
