# Java Spring Boot Web Application Documentation

**Project Name:** Java Seminar Homework - Web Application

**Group Members:**
*   [Your Name] ([Your Neptun Code]) - e.g., Li Yize (ABC123)
*   [Partner's Name] ([Partner's Neptun Code]) - e.g., John Doe (XYZ789)

**Date:** [Current Date]

---

## Introduction

This document details the development and implementation of a server-side web application using Java Spring Boot, as part of the Java Seminar homework. The application integrates various functionalities including user authentication, data management, dynamic charting, and a RESTful API, all built upon a chosen database and a responsive web theme.

Our group chose the **[Name of Chosen Database, e.g., "Calendar Management Database"]** as the foundation for our application. The theme adopted for the user interface is **[Name of Chosen Theme, e.g., "Phantom by HTML5 UP"]**, providing a modern and responsive design.

This documentation outlines the implementation of each task, highlighting key code structures, design decisions, and providing visual evidence through screenshots and code snippets.

---

## Project Overview

The application serves as a comprehensive platform for managing [briefly describe what your app manages, e.g., "calendar events, user interactions, and service requests"]. It features distinct user roles (visitor, registered user, admin) with varying access levels, ensuring a secure and tailored user experience. The backend is powered by Spring Boot, utilizing Spring Data JPA for database interactions, and Thymeleaf for server-side rendering of HTML templates.

---

## 1. Free Responsive Theme (2 points)

**Description:** For the user interface, a free responsive HTML5/CSS3 theme was selected and integrated into the Spring Boot application. The chosen theme provides a modern, clean, and mobile-friendly design, enhancing the overall user experience.

**Implementation Details:**
We chose the **[Name of Your Chosen Theme, e.g., "Phantom"]** theme, which was sourced from [e.g., html5up.net]. The theme's assets (CSS, JavaScript, images) were placed in the `src/main/resources/static/assets` directory of our Spring Boot project. The main layout and styling are applied across all our Thymeleaf templates, ensuring a consistent look and feel.

**Contribution:** [Specify who integrated the theme, e.g., "Li Yize was responsible for integrating the chosen theme and adapting the base templates."]

**Screenshot:**
*   **Main Page with Theme Applied:**
    *   *Place a screenshot here showing your application's main page (`index.html`) with the chosen theme fully integrated. Highlight the responsive design if possible.*

---

## 2. Authentication (Mandatory!) (3 points)

**Description:** The application implements a robust authentication system with distinct roles: "visitor," "registered visitor," and "admin." This system manages user registration, login, and logout functionalities, controlling access to specific parts of the application based on the user's assigned role.

**Implementation Details:**
Spring Security was utilized to handle authentication and authorization.
*   **Roles:**
    *   **Visitor:** Unauthenticated users, can access public pages (e.g., main page, contact form).
    *   **Registered Visitor:** Authenticated users, can access the "Messages" menu.
    *   **Admin:** Authenticated users with administrative privileges, can access the "Admin" menu and potentially other management features.
*   **Security Configuration:** The `SecurityConfig.java` file defines the security rules, including URL access restrictions based on roles, custom login/logout pages, and password encoding.
*   **User Management:** The `User.java` model represents user entities, and `UserRepository.java` handles database interactions for user data.
*   **Authentication Controller:** `AuthController.java` manages the registration and login processes, handling user input and interacting with Spring Security.

**Contribution:** [Specify who implemented authentication, e.g., "John Doe developed the authentication system, including Spring Security configuration, user model, and authentication controller."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/config/SecurityConfig.java` (Relevant parts for role-based access):**
    ```java
    // Place relevant code snippet from SecurityConfig.java here,
    // showing how different URLs are secured based on roles (e.g., .hasRole("ADMIN"), .hasAnyRole("USER", "ADMIN")).
    // Example:
    // @Configuration
    // @EnableWebSecurity
    // public class SecurityConfig extends WebSecurityConfigurerAdapter {
    //     @Override
    //     protected void configure(HttpSecurity http) throws Exception {
    //         http
    //             .authorizeRequests()
    //                 .antMatchers("/admin/**").hasRole("ADMIN")
    //                 .antMatchers("/messages/**").hasAnyRole("USER", "ADMIN")
    //                 .antMatchers("/register", "/login", "/", "/assets/**").permitAll()
    //                 .anyRequest().authenticated()
    //             .and()
    //             .formLogin()
    //                 .loginPage("/login")
    //                 .defaultSuccessUrl("/")
    //                 .permitAll()
    //             .and()
    //             .logout()
    //                 .permitAll();
    //     }
    //     // ... other configurations like password encoder, userDetailsService
    // }
    ```
*   **`src/main/java/com/example/javasemi/controller/AuthController.java` (Registration method):**
    ```java
    // Place relevant code snippet from AuthController.java here,
    // showing the POST method for user registration.
    // Example:
    // @Controller
    // public class AuthController {
    //     @PostMapping("/register")
    //     public String registerUser(@ModelAttribute User user, Model model) {
    //         // ... logic to save user to database with encoded password and default role
    //         return "redirect:/login";
    //     }
    // }
    ```

**Screenshots:**
*   **Login Page:**
    *   *Place a screenshot of your `login.html` page here.*
*   **Registration Page:**
    *   *Place a screenshot of your `register.html` page here.*
*   **Registered Visitor Accessing Messages Menu:**
    *   *Place a screenshot showing a user logged in as a "registered visitor" successfully viewing the "Messages" menu content.*
*   **Admin Accessing Admin Menu:**
    *   *Place a screenshot showing a user logged in as an "admin" successfully viewing the "Admin" menu content.*

---

## 3. Mainpage Menu (2 points)

**Description:** The main page serves as the introduction to our company/service, providing a visually appealing and informative overview.

**Implementation Details:**
The `index.html` Thymeleaf template, located in `src/main/resources/templates/index.html`, is responsible for rendering the main page. It incorporates elements from the chosen responsive theme and presents key information about the application's purpose and offerings. The `PageController.java` handles the request for the root URL (`/`) to display this page.

**Contribution:** [Specify who designed the main page, e.g., "Li Yize designed and implemented the content and layout of the main page."]

**Screenshot:**
*   **Spectacular Main Page:**
    *   *Place a full-page screenshot of your `index.html` here, showcasing its design and content.*

---

## 4. Database Menu (2 points)

**Description:** The "Database" menu provides a direct view of data from selected tables within our chosen database. This demonstrates the application's ability to interact with and display persistent data.

**Implementation Details:**
We display data from three key tables: `Users`, `Services`, and `Calendar` (based on the provided file list).
*   **Models:** `User.java`, `Service.java`, and `Calendar.java` represent the entities for these tables.
*   **Repositories:** `UserRepository.java`, `ServiceRepository.java`, and `CalendarRepository.java` are Spring Data JPA repositories that facilitate CRUD operations and data retrieval from the database.
*   **Controller:** `DatabaseController.java` handles requests for the database views, fetching data from the respective repositories and passing it to the Thymeleaf templates (`database/users.html`, `database/services.html`, `database/calendar.html`).

**Contribution:** [Specify who implemented the database display, e.g., "John Doe implemented the database display functionality, including creating repositories and controller methods."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/repository/UserRepository.java` (Example Repository):**
    ```java
    // Place the content of UserRepository.java here.
    // Example:
    // package com.example.javasemi.repository;
    //
    // import com.example.javasemi.models.User;
    // import org.springframework.data.jpa.repository.JpaRepository;
    // import org.springframework.stereotype.Repository;
    //
    // @Repository
    // public interface UserRepository extends JpaRepository<User, Long> {
    //     User findByUsername(String username);
    // }
    ```
*   **`src/main/java/com/example/javasemi/controller/DatabaseController.java` (Method for displaying users):**
    ```java
    // Place the relevant method from DatabaseController.java here,
    // showing how user data is fetched and added to the model.
    // Example:
    // @Controller
    // @RequestMapping("/database")
    // public class DatabaseController {
    //     @Autowired
    //     private UserRepository userRepository;
    //
    //     @GetMapping("/users")
    //     public String showUsers(Model model) {
    //         model.addAttribute("users", userRepository.findAll());
    //         return "database/users";
    //     }
    //     // ... similar methods for services and calendar
    // }
    ```

**Screenshots:**
*   **Users Data Display (`database/users.html`):**
    *   *Place a screenshot of the page displaying user data from the database.*
*   **Services Data Display (`database/services.html`):**
    *   *Place a screenshot of the page displaying service data from the database.*
*   **Calendar Data Display (`database/calendar.html`):**
    *   *Place a screenshot of the page displaying calendar data from the database.*

---

## 5. Contact Menu (3 points)

**Description:** The "Contact" menu features a form allowing visitors to send messages to the site owner. This form includes server-side validation to ensure data integrity and saves the submitted information directly to the database.

**Implementation Details:**
*   **Contact Form:** The `contact.html` Thymeleaf template (`src/main/resources/templates/contact.html`) contains the HTML form for message submission.
*   **Server-Side Validation:** The `Message.java` model (`src/main/java/com/example/javasemi/models/Message.java`) includes validation annotations (e.g., `@NotEmpty`, `@Email`) to enforce data constraints. The `PageController.java` (or a dedicated `ContactController`) handles the form submission, applying these validations. If validation fails, error messages are displayed back to the user.
*   **Saving to Database:** Upon successful validation, the message data is saved to the database via `MessageRepository.java` (`src/main/java/com/example/javasemi/repository/MessageRepository.java`).

**Contribution:** [Specify who implemented the contact form and its logic, e.g., "Li Yize developed the contact form, including server-side validation and database persistence for messages."]

**Code Snippet:**
*   **`src/main/resources/templates/contact.html` (Form structure with Thymeleaf validation):**
    ```html
    <!-- Place relevant HTML snippet from contact.html here,
         showing the form fields and how Thymeleaf displays validation errors. -->
    <!-- Example:
    <form th:action="@{/contact}" th:object="${message}" method="post">
        <input type="text" th:field="*{name}" placeholder="Your Name"/>
        <p th:if="${#fields.hasErrors('name')}" th:errors="*{name}"></p>
        <input type="email" th:field="*{email}" placeholder="Your Email"/>
        <p th:if="${#fields.hasErrors('email')}" th:errors="*{email}"></p>
        <textarea th:field="*{content}" placeholder="Your Message"></textarea>
        <p th:if="${#fields.hasErrors('content')}" th:errors="*{content}"></p>
        <button type="submit">Send Message</button>
    </form>
    -->
    ```
*   **`src/main/java/com/example/javasemi/controller/PageController.java` (Method for handling contact form submission):**
    ```java
    // Place the relevant method from PageController.java here,
    // showing how the @Valid annotation is used and how messages are saved.
    // Example:
    // @Controller
    // public class PageController {
    //     @Autowired
    //     private MessageRepository messageRepository;
    //
    //     @PostMapping("/contact")
    //     public String submitContactForm(@Valid @ModelAttribute("message") Message message, BindingResult bindingResult, Model model) {
    //         if (bindingResult.hasErrors()) {
    //             return "contact"; // Return to contact page to show errors
    //         }
    //         message.setTimestamp(LocalDateTime.now()); // Set current time
    //         messageRepository.save(message);
    //         model.addAttribute("successMessage", "Your message has been sent!");
    //         return "contact"; // Or redirect to a success page
    //     }
    // }
    ```

**Screenshots:**
*   **Contact Form:**
    *   *Place a screenshot of your `contact.html` page, showing the form fields.*
*   **Validation Error Message:**
    *   *Place a screenshot showing the contact form with a server-side validation error displayed (e.g., trying to submit with an invalid email).*

---

## 6. Messages Menu (3 points)

**Description:** The "Messages" menu allows registered users to view all messages submitted through the contact form. Messages are displayed in descending order of submission time, with the newest message appearing first, and each message includes its sending timestamp. This menu is only accessible to logged-in users.

**Implementation Details:**
*   **Access Control:** As specified in the authentication section, access to this menu is restricted to "registered visitor" and "admin" roles via Spring Security configuration.
*   **Message Retrieval:** The `PageController.java` (or a dedicated `MessageController`) fetches all messages from the `MessageRepository.java`.
*   **Sorting and Display:** Messages are retrieved and sorted in descending order by their `timestamp` field. The `messages.html` Thymeleaf template (`src/main/resources/templates/messages.html`) iterates through the sorted list and displays each message along with its sender's name, email, content, and the exact sending time.

**Contribution:** [Specify who implemented the messages display, e.g., "John Doe implemented the messages display, including sorting and access control."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/controller/PageController.java` (Method for displaying messages):**
    ```java
    // Place the relevant method from PageController.java here,
    // showing how messages are fetched and sorted.
    // Example:
    // @Controller
    // public class PageController {
    //     @Autowired
    //     private MessageRepository messageRepository;
    //
    //     @GetMapping("/messages")
    //     public String showMessages(Model model) {
    //         List<Message> messages = messageRepository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"));
    //         model.addAttribute("messages", messages);
    //         return "messages";
    //     }
    // }
    ```
*   **`src/main/resources/templates/messages.html` (Thymeleaf loop for displaying messages):**
    ```html
    <!-- Place relevant HTML snippet from messages.html here,
         showing the Thymeleaf loop to display messages and their timestamps. -->
    <!-- Example:
    <div th:each="message : ${messages}">
        <h3>From: <span th:text="${message.name}"></span> (<span th:text="${message.email}"></span>)</h3>
        <p>Sent: <span th:text="${#temporals.format(message.timestamp, 'yyyy-MM-dd HH:mm:ss')}"></span></p>
        <p th:text="${message.content}"></p>
        <hr/>
    </div>
    -->
    ```

**Screenshot:**
*   **Messages Page:**
    *   *Place a screenshot of the "Messages" page, showing multiple messages displayed in descending order with their timestamps.*

---

## 7. Chart Menu (2 points)

**Description:** The "Chart" menu presents a dynamic chart based on data retrieved from the database. This feature utilizes Chart.js to visualize data, offering insights into the application's information.

**Implementation Details:**
*   **Chart.js Integration:** The `charts.html` Thymeleaf template (`src/main/resources/templates/charts.html`) includes the Chart.js library.
*   **Data Provision:** `ChartController.java` (`src/main/java/com/example/javasemi/controller/ChartController.java`) is responsible for fetching relevant data from the database (e.g., using `ServiceRepository` or `CalendarRepository`) and exposing it as a JSON endpoint or directly adding it to the model for JavaScript to consume.
*   **Dynamic Chart Generation:** JavaScript code within `charts.html` (or an external JS file) uses the data provided by the controller to render a chart (e.g., bar chart, pie chart) using Chart.js.

**Contribution:** [Specify who implemented the chart functionality, e.g., "Li Yize implemented the chart page, integrating Chart.js and preparing data from the database."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/controller/ChartController.java` (Method providing data for the chart):**
    ```java
    // Place the relevant method from ChartController.java here,
    // showing how data is prepared for the chart (e.g., a list of counts or values).
    // Example:
    // @RestController // Or @Controller with @ResponseBody
    // @RequestMapping("/api/charts")
    // public class ChartController {
    //     @Autowired
    //     private ServiceRepository serviceRepository;
    //
    //     @GetMapping("/service-counts")
    //     public Map<String, Long> getServiceCounts() {
    //         // Example: Count services by type
    //         List<Object[]> results = serviceRepository.countServicesByType(); // Assuming a custom query
    //         Map<String, Long> serviceCounts = new HashMap<>();
    //         for (Object[] result : results) {
    //             serviceCounts.put((String) result[0], (Long) result[1]);
    //         }
    //         return serviceCounts;
    //     }
    // }
    ```
*   **`src/main/resources/templates/charts.html` (Chart.js integration and data fetching):**
    ```html
    <!-- Place relevant HTML/JavaScript snippet from charts.html here,
         showing how Chart.js is initialized and data is fetched (e.g., via AJAX or directly from Thymeleaf model). -->
    <!-- Example:
    <canvas id="myChart"></canvas>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script th:inline="javascript">
        /*<![CDATA[*/
        const serviceData = /*[[${serviceCounts}]]*/ {}; // If data is passed directly
        // Or fetch via AJAX:
        // fetch('/api/charts/service-counts')
        //     .then(response => response.json())
        //     .then(data => {
        //         const labels = Object.keys(data);
        //         const values = Object.values(data);
        //         const ctx = document.getElementById('myChart').getContext('2d');
        //         new Chart(ctx, {
        //             type: 'bar',
        //             data: {
        //                 labels: labels,
        //                 datasets: [{
        //                     label: '# of Services',
        //                     data: values,
        //                     backgroundColor: 'rgba(75, 192, 192, 0.2)',
        //                     borderColor: 'rgba(75, 192, 192, 1)',
        //                     borderWidth: 1
        //                 }]
        //             },
        //             options: {
        //                 scales: {
        //                     y: { beginAtZero: true }
        //                 }
        //             }
        //         });
        //     });
        /*]]>*/
    </script>
    ```

**Screenshot:**
*   **Charts Page:**
    *   *Place a screenshot of your "Charts" page, displaying a functional chart generated by Chart.js.*

---

## 8. CRUD Menu (3 points)

**Description:** This section implements a full CRUD (Create, Read, Update, Delete) application for one specific table in the database. This demonstrates comprehensive data management capabilities within the web application.

**Implementation Details:**
We chose the **`Calendar`** table for our CRUD operations (based on `calendar-crud.html` and `calendar-edit.html`).
*   **Model:** `Calendar.java` (`src/main/java/com/example/javasemi/models/Calendar.java`) represents the calendar event entity.
*   **Repository:** `CalendarRepository.java` (`src/main/java/com/example/javasemi/repository/CalendarRepository.java`) provides the necessary methods for interacting with the `calendar` table.
*   **Controller:** `CalendarController.java` (`src/main/java/com/example/javasemi/controller/CalendarController.java`) handles all CRUD requests:
    *   **Read:** Displays all calendar events in a table (`calendar-crud.html`).
    *   **Create:** Provides a form to add new calendar events.
    *   **Update:** Allows modification of existing calendar events (`calendar-edit.html`).
    *   **Delete:** Removes calendar events from the database.

**Contribution:** [Specify who implemented the CRUD functionality, e.g., "John Doe implemented the CRUD operations for the Calendar table, including controller logic, forms, and display pages."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/controller/CalendarController.java` (CRUD methods):**
    ```java
    // Place relevant methods from CalendarController.java here,
    // showing examples of GET for display, POST for create, GET/POST for update, and GET for delete.
    // Example:
    // @Controller
    // @RequestMapping("/calendar")
    // public class CalendarController {
    //     @Autowired
    //     private CalendarRepository calendarRepository;
    //
    //     @GetMapping("/crud")
    //     public String listCalendarEvents(Model model) {
    //         model.addAttribute("events", calendarRepository.findAll());
    //         model.addAttribute("newEvent", new Calendar()); // For the add form
    //         return "calendar-crud";
    //     }
    //
    //     @PostMapping("/crud/add")
    //     public String addCalendarEvent(@ModelAttribute Calendar newEvent) {
    //         calendarRepository.save(newEvent);
    //         return "redirect:/calendar/crud";
    //     }
    //
    //     @GetMapping("/crud/edit/{id}")
    //     public String showEditForm(@PathVariable Long id, Model model) {
    //         Calendar event = calendarRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid event Id:" + id));
    //         model.addAttribute("event", event);
    //         return "calendar-edit";
    //     }
    //
    //     @PostMapping("/crud/update/{id}")
    //     public String updateCalendarEvent(@PathVariable Long id, @ModelAttribute Calendar eventDetails) {
    //         Calendar event = calendarRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid event Id:" + id));
    //         event.setTitle(eventDetails.getTitle());
    //         event.setStartDate(eventDetails.getStartDate());
    //         event.setEndDate(eventDetails.getEndDate());
    //         calendarRepository.save(event);
    //         return "redirect:/calendar/crud";
    //     }
    //
    //     @GetMapping("/crud/delete/{id}")
    //     public String deleteCalendarEvent(@PathVariable Long id) {
    //         calendarRepository.deleteById(id);
    //         return "redirect:/calendar/crud";
    //     }
    // }
    ```
*   **`src/main/resources/templates/calendar-crud.html` (Table display and action links):**
    ```html
    <!-- Place relevant HTML snippet from calendar-crud.html here,
         showing the table displaying events and links/buttons for edit and delete. -->
    <!-- Example:
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Start Date</th>
                <th>End Date</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <tr th:each="event : ${events}">
                <td th:text="${event.id}"></td>
                <td th:text="${event.title}"></td>
                <td th:text="${event.startDate}"></td>
                <td th:text="${event.endDate}"></td>
                <td>
                    <a th:href="@{/calendar/crud/edit/{id}(id=${event.id})}">Edit</a>
                    <a th:href="@{/calendar/crud/delete/{id}(id=${event.id})}" onclick="return confirm('Are you sure?');">Delete</a>
                </td>
            </tr>
        </tbody>
    </table>
    <form th:action="@{/calendar/crud/add}" th:object="${newEvent}" method="post">
        <input type="text" th:field="*{title}" placeholder="New Event Title"/>
        <input type="date" th:field="*{startDate}"/>
        <input type="date" th:field="*{endDate}"/>
        <button type="submit">Add Event</button>
    </form>
    -->
    ```

**Screenshots:**
*   **Calendar Events Table (`calendar-crud.html`):**
    *   *Place a screenshot of the page showing the list of calendar events with "Edit" and "Delete" options.*
*   **Insert New Record Form:**
    *   *Place a screenshot of the form used to add a new calendar event.*
*   **Modify Record Form (`calendar-edit.html`):**
    *   *Place a screenshot of the form used to edit an existing calendar event.*

---

## 9. RESTful API (2 points)

**Description:** A RESTful API has been implemented to expose certain application data programmatically. This allows external clients or other services to interact with our application's data using standard HTTP methods.

**Implementation Details:**
We implemented a RESTful API for **[e.g., "Service data"]** using `ServiceApiController.java` (`src/main/java/com/example/javasemi/controller/ServiceApiController.java`).
*   **API Endpoints:** The controller defines endpoints for common REST operations (e.g., `GET /api/services` to retrieve all services, `GET /api/services/{id}` to get a single service, `POST /api/services` to create a new service).
*   **Data Format:** The API typically returns data in JSON format.
*   **Testing:** The API's functionality was verified using both cURL (command-line tool) and Postman (API development environment).

**Contribution:** [Specify who implemented the RESTful API, e.g., "Li Yize developed the RESTful API endpoints for service management."]

**Code Snippet:**
*   **`src/main/java/com/example/javasemi/controller/ServiceApiController.java` (Example GET/POST endpoint):**
    ```java
    // Place relevant methods from ServiceApiController.java here,
    // showing a GET endpoint to retrieve services and a POST endpoint to create one.
    // Example:
    // @RestController
    // @RequestMapping("/api/services")
    // public class ServiceApiController {
    //     @Autowired
    //     private ServiceRepository serviceRepository;
    //
    //     @GetMapping
    //     public List<Service> getAllServices() {
    //         return serviceRepository.findAll();
    //     }
    //
    //     @GetMapping("/{id}")
    //     public ResponseEntity<Service> getServiceById(@PathVariable Long id) {
    //         return serviceRepository.findById(id)
    //                 .map(ResponseEntity::ok)
    //                 .orElse(ResponseEntity.notFound().build());
    //     }
    //
    //     @PostMapping
    //     public ResponseEntity<Service> createService(@RequestBody Service service) {
    //         Service savedService = serviceRepository.save(service);
    //         return ResponseEntity.status(HttpStatus.CREATED).body(savedService);
    //     }
    // }
    ```

**Screenshots:**
*   **cURL Test Output:**
    *   *Place a screenshot of your terminal showing a cURL command (e.g., `curl http://localhost:8080/api/services`) and its JSON output.*
*   **Postman Test Output:**
    *   *Place a screenshot of Postman showing a successful API request (e.g., GET or POST) and its response body.*

---

## 10. Admin Menu (2 points)

**Description:** The "Admin" menu provides a dedicated interface for administrative tasks. This menu is strictly accessible only to users with the "admin" role, ensuring secure management of the application.

**Implementation Details:**
*   **Access Control:** Access to the `/admin` URL and its sub-pages is restricted to users with the "ADMIN" role, as configured in `SecurityConfig.java`.
*   **Admin Page:** The `admin.html` Thymeleaf template (`src/main/resources/templates/admin.html`) serves as the main administrative dashboard. It can contain links to other administrative functions (e.g., user management, system settings).
*   **Controller:** `AdminController.java` (`src/main/java/com/example/javasemi/controller/AdminController.java`) handles requests related to the admin section.

**Contribution:** [Specify who implemented the admin menu, e.g., "John Doe implemented the admin page and ensured its role-based access control."]

**Screenshot:**
*   **Admin Page:**
    *   *Place a screenshot of your `admin.html` page, demonstrating its content and indicating that it's an admin-only section.*

---

## 11. Upload and Implement Your Application on the Given Linux Site (Mandatory!) (2 points)

**Description:** The application has been successfully deployed as a WAR file on the specified Linux server (`http://rivendell.nje.hu:9443/`). This step is crucial for the evaluation of the project's operational readiness.

**Implementation Details:**
*   **WAR File Generation:** The Spring Boot application was packaged into a `.war` file using Maven (`mvn clean package`). The `pom.xml` was configured to produce a deployable WAR.
*   **Naming Convention:** The WAR file was named `[your_neptun_code]-se.war` (e.g., `abc123-se.war`).
*   **Deployment:** The WAR file was uploaded to the Linux server and deployed on the application server (e.g., Tomcat) running on port 9443.

**Contribution:** [Specify who handled the deployment, e.g., "Li Yize was responsible for building the WAR file and deploying the application to the Linux server."]

**Screenshot:**
*   **Application Running on Linux Server:**
    *   *Place a screenshot of your deployed application running in a web browser, clearly showing the URL `http://rivendell.nje.hu:9443/[your_neptun_code]-se/` (or similar, depending on context path) and the application's content.*

---

## 12. Use the GitHub Version Control System (Mandatory!) (2 points)

**Description:** The entire project development process was managed using Git and hosted on GitHub. This ensures proper version control, collaboration, and a transparent development history. The repository is public to allow for verification.

**Implementation Details:**
*   **Repository:** The project is hosted on a public GitHub repository at [Your GitHub Repository URL].
*   **Commit History:** Development was conducted in at least 5 distinct steps, with meaningful commit messages reflecting the progress of the project.
*   **Identification:** Commits are associated with our respective GitHub accounts, clearly identifying the contributor for each change.

**Contribution:** [Specify who managed GitHub, e.g., "Both Li Yize and John Doe actively contributed to the GitHub repository, ensuring regular commits and proper version control."]

**Screenshot:**
*   **GitHub Repository Commit History:**
    *   *Place a screenshot of your GitHub repository's commit history page, showing at least 5 distinct commits with clear messages and author information.*

---

## 13. Use the Project Work Method on GitHub (2 points)

**Description:** Our group utilized GitHub's project management features and collaborative workflows to organize tasks and track individual contributions throughout the development process.

**Implementation Details:**
*   **Branches:** We used feature branches for developing specific functionalities before merging them into the main branch.
*   **Pull Requests:** Changes were reviewed and merged via pull requests, facilitating code review and ensuring quality.
*   **Issue Tracking (Optional but good to mention):** [If you used GitHub Issues, mention it here, e.g., "GitHub Issues were used to track tasks and bugs, assigning them to specific group members."]
*   **Contribution Visibility:** Commit messages and pull request history clearly indicate which group member was responsible for which part of the task.

**Contribution:** [Specify who managed the project workflow, e.g., "John Doe primarily managed the GitHub project workflow, including creating branches and reviewing pull requests, while Li Yize focused on feature development."]

**Screenshot:**
*   **GitHub Contributions Graph / Pull Request History:**
    *   *Place a screenshot of your GitHub repository's contributions graph or a list of pull requests, demonstrating active collaboration and individual contributions.*

---

## 14. Create at least 15 pages of documentation (in PDF format) (Mandatory!)

**Description:** This comprehensive documentation, provided in PDF format, details the entire project, from initial setup to deployment. It includes screenshots and in-depth explanations of how each task was implemented within the application.

**Implementation Details:**
This Markdown document serves as the foundation for the final PDF documentation. It will be converted to PDF, ensuring all screenshots and code snippets are correctly embedded and formatted. Each section thoroughly describes the implementation, referencing specific files and code logic.

---

## Conclusion

This project successfully developed a Java Spring Boot web application fulfilling all the specified requirements. We gained valuable experience in server-side web development, database integration, security implementation, and collaborative project management using Git and GitHub. The application demonstrates a functional and secure platform for [reiterate main purpose, e.g., "managing calendar events and user interactions"].

**Future Improvements:**
*   [Suggest 1-2 potential future enhancements, e.g., "Implement a more advanced search functionality for database tables." or "Add user profile management features."]

---

## Appendices

**Deployed Application URL:**
`http://rivendell.nje.hu:9443/[your_neptun_code]-se/`

**GitHub Repository URL:**
`[Your Public GitHub Repository URL]`

**Login Details:**
*   **Admin User:**
    *   Username: `admin`
    *   Password: `[Your Admin Password]`
*   **Registered User:**
    *   Username: `user`
    *   Password: `[Your User Password]`
*   **Database Connection Details:**
    *   [If applicable and safe to share, provide details here. Otherwise, state that it's configured in `application.properties`.]
    *   e.g., `spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name`
    *   `spring.datasource.username=your_db_user`
    *   `spring.datasource.password=your_db_password`

---