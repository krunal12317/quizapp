# Getting Started with EQuiz Application

## Features
- **Question Management**: predefined quiz questions upon startup
- **User Management**: Creates a default test user account for immediate access
    - Username: `dummyuser@gmail.com`
    - Password: `password@123`
- **Security**: Implements HTTP Basic Authentication for secure API access
- **Data Storage**: Utilizes in-memory database for fast data persistence and retrieval
- **Complete CRUD Operations**: Supports full quiz response management and user data operations

### Prerequiste for Local Setup
- Java 17 or above install in your system
- Maven install in your system
- Used Lombok to reduce boiler plate code hence we need to enable annotation processor. 
![img_1.png](img_1.png)

### Local Setup
- Install all maven dependencies by running `mvnw install` 
- Start the backend services in intellij as shown below or in cmd by `mvnw spring-boot:run` 

![img.png](img.png)

### Swagger URL 
- URL - http://localhost:8080/swagger-ui.html

### In Memory database 
 - URL - http://localhost:8080/h2-console
 - To access DB, Please open above url and put jdbc url as **jdbc:h2:mem:safrasarasindb**
 - Click on "Connect"

