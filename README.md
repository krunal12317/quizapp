## equiz-frontend
A React-based user interface for the Employee Quiz system that provides an interactive quiz experience for employees.

The frontend has below feature:

- **Question Management**: predefined quiz questions upon startup
- **User Management**: Creates a default test user account for immediate access
    - Username: `dummyuser@gmail.com`
    - Password: `password@123`
- **Security**: Implements HTTP Basic Authentication for secure API access
- **Data Storage**: Utilizes in-memory database for fast data persistence and retrieval
- **Complete CRUD Operations**: Supports full quiz response management and user data operations

## equiz
A backend application to save all user responses utilizing in-memory database

The frontend is designed to work with two different data sources:

**With Backend Service:**
- Connects to a Spring Boot backend service when available
- Stores all quiz responses and user data in the backend's in-memory database
- Provides full data persistence and retrieval capabilities

**Standalone Mode:**
- Falls back to sample data when no backend service is detected
- Maintains user responses in local application state
- Sample credentails **dummy@example.com / password123**


**Note** -  Setup instructions for both projects can be found in their respective folder readme files.


