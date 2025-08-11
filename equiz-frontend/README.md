# Employee Quiz Application - Frontend

A React-based user interface for the Employee Quiz system that provides an interactive quiz experience for employees.

## Backend Integration

The frontend is designed to work with two different data sources:

**With Backend Service:**
- Connects to a Spring Boot backend service when available
- Stores all quiz responses and user data in the backend's in-memory database
- Provides full data persistence and retrieval capabilities

**Standalone Mode:**
- Falls back to sample data when no backend service is detected
- Maintains user responses in local application state
- Sample credentails **dummy@example.com / password123**

## Architecture

The application automatically detects backend availability and seamlessly switches between connected and standalone modes, ensuring a consistent user experience regardless of the backend service status.

### Prerequiste for Local Setup
- Install nodejs

## Getting Started

To install the application dependencies, navigate to the project directory and execute:
### `npm install`

To run the application locally, navigate to the project directory and execute:

### `npm start`

The application will launch at [http://localhost:3000](http://localhost:3000) and automatically open in your default browser.

