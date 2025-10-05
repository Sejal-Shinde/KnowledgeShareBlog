# KnowledgeShareBlog - Eclipse Dynamic Web Project

## Description
A simple blog platform built using Servlet, JSP, JDBC, HTML, CSS, and Bootstrap. Uses Oracle Database for persistence.

## Setup
1. Import this as an existing Dynamic Web Project in Eclipse (or create a new Dynamic Web Project and copy contents).
2. Add Oracle JDBC driver (ojdbc) to `WEB-INF/lib` or server classpath.
3. Update DBConnection.java with your Oracle DB URL, username, and password.
4. Run the `sql/schema.sql` on your Oracle database to create tables and seed data.
5. Deploy to a Servlet container (Apache Tomcat 9+ recommended).

## Notes
- Passwords are stored in plain text for demo purposes. **DO NOT** use plain text in production—use salted hashing (BCrypt).
- This project is intentionally minimal and focuses on core functionality. You can extend:
  - Pagination, search, comments, likes
  - Image uploads with proper file storage
  - Input sanitization and XSS protection
  - CSRF protection and stronger authentication
