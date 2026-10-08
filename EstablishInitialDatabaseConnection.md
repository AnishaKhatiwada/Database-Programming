*Expected Output
The Java terminal should display a successful-operation message. The MySQL verification command should show the corresponding database state.

*Theory
JDBC (Java Database Connectivity) allows a Java program to communicate with a relational database. DriverManager is used to establish a Connection. The Connection represents the link between Java and MySQL.

*Objective
Connect a Java application to the MySQL database using JDBC.




DriverManager → manages JDBC drivers
getConnection() → establishes connection with database
URL → tells Java which database to connect to
USER → database username
PASSWORD → database password
Connection con → stores the established connection