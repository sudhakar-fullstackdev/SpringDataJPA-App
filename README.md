# 06-SpringDataJPA-App

A simple Spring Boot application demonstrating the use of **Spring Data JPA** for database interactions with **MySQL**.

## 🚀 Features
- **Spring Data JPA**: For easy repository-based data access.
- **MySQL Integration**: Persistent storage for user data.
- **Lombok**: Reduced boilerplate code for Entities.
- **Auto-Increment IDs**: Handled by the database using `GenerationType.IDENTITY`.
- **Automatic Schema Management**: Table creation and updates via Hibernate `ddl-auto=update`.

## 🛠️ Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- **MySQL Database Server**

## ⚙️ Configuration
Update your database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sbms87
spring.datasource.username=root
spring.datasource.password=Password
```

## 🏃 Running the Application
1. **Clone the repository**:
   ```bash
   git clone https://github.com/sudhakar-fullstackdev/SpringDataJPA-App.git
   ```
2. **Build the project**:
   ```bash
   ./mvnw clean compile
   ```
3. **Run the app**:
   ```bash
   ./mvnw spring-boot:run
   ```

*Upon startup, the application automatically saves a sample user to the database.*

## 📂 Project Structure
- `com.example.Application`: Main entry point.
- `com.example.entity.UserInfoEntity`: The JPA Entity (Lombok @Data).
- `com.example.repo.UserInfoRepository`: The Spring Data Repository.
- `com.example.service.UserInfoService`: Service logic for data operations.

## 📝 License
This project is open-source and available under the [MIT License](LICENSE).
