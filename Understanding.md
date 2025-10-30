# Project Structure

### Entity/Model:

The **Entity** (or Model) defines the structure of the data used in your application and stored in the database. It lists the data fields, their types, and how they relate to other entities. Entities don’t include any business logic, they’re just blueprints for your data. Each entity maps directly to a database table using **Java Persistence API (JPA)** annotations. For example, `@Entity` marks a class as a database table, and `@Id` defines the primary key. These annotations let JPA automatically handle the conversion between Java objects and SQL operations.

### Repository:

The **Repository** layer handles data access and manages how the application interacts with the database. With Spring, you don’t need to write SQL queries manually. Instead, you can define interfaces that Spring translates into queries for you. A repository can extend `JpaRepository`, `CrudRepository`, or a custom interface, giving you built-in methods as well as the ability to define your own. Repositories create an abstraction over the data layer, so you can access and modify data without needing to understand every detail of the database schema.

### Service:

The **Service** layer contains the main business logic of your application and handles data processing and manipulation. It acts as the intermediary between the repository and the controller. By using the Spring annotation `@Service`, the class becomes a Spring-managed  **Bean** , which means you do not need to manually create instances — Spring will automatically inject it wherever it is needed using  **Dependency Injection** .

As a best practice, the service layer should be **centralized and reusable** for different parts of the application. Service class names should be generalized to the domain or principal concept rather than a specific use case. For example, instead of naming a class `UserEmailValidationService`, it could be named `UserService` and include multiple user-related business operations.

### Controller:

The **Controller** layer handles interactions with clients through HTTP requests such as GET, POST, PUT, and DELETE. You use `@RestController` or `@Controller` to define the class, and `@RequestMapping` to set the base endpoint for the controller. The controller does not contain business logic; its role is to route requests to the appropriate service methods and return responses.

You can also use annotations like `@PathVariable` to capture dynamic values from the URL path. For example, in a URL like `/users/42`, `@PathVariable` can extract the `42` and pass it as a parameter to the controller method. This allows your endpoints to handle requests for specific resources dynamically.
