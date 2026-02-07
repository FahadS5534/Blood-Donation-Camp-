# Blood Donation Camp

A full-stack web application for managing blood donations, donors, inventory, and blood requests using Java Servlets, JSP, and MySQL.

## Project Structure

```
ServletJSP/
├── src/main/
│   ├── java/com/fahad/
│   │   ├── dao/                 # Data Access Objects
│   │   │   ├── BloodInventoryDAO.java
│   │   │   ├── BloodRequestDAO.java
│   │   │   ├── DonationDAO.java
│   │   │   └── UserDAO.java
│   │   ├── model/              # Entity Classes
│   │   │   ├── BloodInventory.java
│   │   │   ├── BloodRequest.java
│   │   │   ├── Donation.java
│   │   │   └── User.java
│   │   ├── servlet/            # Controllers
│   │   │   ├── BloodRequestServlet.java
│   │   │   ├── DashboardServlet.java
│   │   │   ├── DonorRegistrationServlet.java
│   │   │   ├── InventoryServlet.java
│   │   │   ├── LoginServlet.java
│   │   │   ├── LogoutServlet.java
│   │   │   ├── RecordDonationServlet.java
│   │   │   └── RegisterServlet.java
│   │   ├── util/               # Utilities
│   │   │   └── DBConnection.java
│   │   └── HelloServlet.java
│   └── webapp/
│       ├── index.jsp           # Home page
│       ├── login.jsp           # Login page
│       ├── register.jsp        # User registration
│       ├── dashboard.jsp       # Main dashboard
│       ├── donor-registration.jsp
│       ├── record-donation.jsp
│       ├── blood-request.jsp
│       ├── inventory.jsp
│       ├── error404.jsp
│       ├── error500.jsp
│       └── WEB-INF/web.xml
├── pom.xml                     # Maven configuration
└── database_schema.sql         # Database schema

```

## Features

### 1. **User Management**
- User registration with validation
- Secure login with session management
- User profile management
- Logout functionality

### 2. **Donor Management**
- Donor registration with blood type
- Donor profile management
- Health status tracking
- Donation history

### 3. **Blood Donation Recording**
- Record new blood donations
- Track donation details (date, units, hospital)
- Update blood inventory automatically
- View donation history

### 4. **Blood Inventory Management**
- Real-time inventory tracking
- Add/remove blood units
- Track reserved units
- Blood availability status by type

### 5. **Blood Request Management**
- Create blood requests from hospitals
- Urgency level tracking (Low, Medium, High, Critical)
- Request status management
- View all open requests

## Technologies Used

- **Backend**: Java Servlets, JSP
- **Database**: MySQL
- **Build Tool**: Maven
- **Web Server**: Apache Tomcat
- **Frontend**: HTML5, CSS3, JavaScript

## Database Setup

### Prerequisites
- MySQL Server (5.7+)
- Java 8 or higher
- Maven 3.6+
- Apache Tomcat 9.0+

### Installation Steps

1. **Create Database**
   ```bash
   mysql -u root -p
   ```
   
2. **Run SQL Script**
   ```sql
   source database_schema.sql;
   ```

3. **Database Configuration**
   - Edit [com/fahad/util/DBConnection.java](src/main/java/com/fahad/util/DBConnection.java)
   - Update MySQL connection details:
     ```java
     private static final String URL = "jdbc:mysql://localhost:3306/blood_donation_db";
     private static final String USER = "root";
     private static final String PASSWORD = "your_password";
     ```

## Building the Project

### Using Maven

```bash
# Clean and build
mvn clean install

# Package as WAR
mvn package

# Run on Tomcat
# Copy target/ServletJSP.war to tomcat/webapps/
```

## Running the Application

1. **Start MySQL Server**
2. **Deploy to Tomcat**
3. **Access the application**
   ```
   http://localhost:8080/ServletJSP/
   ```

## Default Login Credentials

```
Username: testuser
Password: password123
```

## API Endpoints

### Authentication
- `GET /login` - Display login page
- `POST /login` - Process login
- `GET /register` - Display registration page
- `POST /register` - Process registration
- `GET /logout` - Logout user

### Dashboard
- `GET /dashboard` - Main dashboard

### Donor Management
- `GET /donorRegistration` - Donor registration form
- `POST /donorRegistration` - Register as donor

### Donations
- `GET /recordDonation` - Record donation form
- `POST /recordDonation` - Record new donation

### Blood Requests
- `GET /bloodRequest` - View blood requests
- `POST /bloodRequest` - Create blood request

### Inventory
- `GET /inventory` - View inventory
- `POST /inventory` - Manage inventory (add/remove units)

## Database Tables

### Users
- user_id (Primary Key)
- username (Unique)
- email (Unique)
- password
- first_name
- last_name
- phone
- created_at
- updated_at

### Donors
- donor_id (Primary Key)
- user_id (Foreign Key)
- date_of_birth
- blood_type
- weight
- health_status
- last_donation_date
- is_active
- medical_history
- created_at
- updated_at

### Donations
- donation_id (Primary Key)
- donor_id (Foreign Key)
- donation_date
- blood_type
- units_donated
- status (Pending, Completed, Cancelled)
- notes
- hospital_name
- created_at

### Blood Inventory
- inventory_id (Primary Key)
- blood_type (Unique)
- units_available
- units_reserved
- expiry_date
- last_updated

### Blood Requests
- request_id (Primary Key)
- blood_type
- units_needed
- patient_name
- hospital_name
- urgency (Low, Medium, High, Critical)
- status (Open, Fulfilled, Cancelled)
- request_date
- created_at

## Blood Types Supported

- O+ (O Positive)
- O- (O Negative)
- A+ (A Positive)
- A- (A Negative)
- B+ (B Positive)
- B- (B Negative)
- AB+ (AB Positive)
- AB- (AB Negative)

## Security Features

- Password encryption (recommended: use BCrypt in production)
- Session-based authentication
- CSRF protection ready
- SQL injection prevention (Prepared Statements)
- Input validation
- HTTP-only cookies for sessions

## Future Enhancements

1. Password encryption using BCrypt
2. Email verification for registration
3. SMS notifications for blood requests
4. Blood compatibility matching algorithm
5. Advanced reporting and statistics
6. Appointment scheduling system
7. Admin dashboard
8. Two-factor authentication
9. RESTful API endpoints
10. Mobile application

## Troubleshooting

### Database Connection Issues
- Verify MySQL server is running
- Check database name and credentials
- Ensure MySQL JDBC driver is in classpath

### Session Issues
- Clear browser cookies
- Restart Tomcat server
- Check session timeout settings in web.xml

### Maven Build Issues
```bash
# Update dependencies
mvn dependency:resolve

# Clean Maven cache
mvn clean dependency:purge-local-repository
```

## Performance Optimization

- Add database indexes on frequently queried columns
- Implement connection pooling (HikariCP)
- Cache frequently accessed data
- Use prepared statements for all queries
- Optimize JSP pages with caching

## License

This project is open source and available under the MIT License.

## Author

Developed by: Fahad

## Support

For issues and questions, please refer to the documentation or contact support.

## Deployment Checklist

- [ ] MySQL database created and configured
- [ ] DBConnection credentials updated
- [ ] pom.xml dependencies resolved
- [ ] WAR file built successfully
- [ ] Tomcat server configured
- [ ] Application deployed
- [ ] Database schema imported
- [ ] Test user created
- [ ] Login functionality verified
- [ ] Session management working
