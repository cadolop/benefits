benefits
=================

Overview
---
The goal of this Component is get customer and purchase of two databases: dbs2/as400 and sqlserver and then response API Rest.

Requirements
----

- Spring Framework and Spring Boot
- Gradle 
- Java 17
- SQL Server
- AS400
- Payara 6

Configuration prerequisites
----

Before start is necessary to configure the below credentials as an environment variables in your pc/Mac

Build
----

1 Test your changes
```shell
$ ./gradlew test
```

2 Build the war file
```shell
$ ./gradlew clean war
```

3 Setting application.properties
```properties
# Output logs
olimpica.benefits.logs.console=CONSOLE|DATABASE
```

4 Setting JDK 11 java.security remove TLSv1
```properties
jdk.tls.disabledAlgorithms=SSLv3, TLSv1.1, RC4, DES, MD5withRSA ...
```

5 EndPoints Services [Get]
```cURL
http://localhost:8080/benefits/health
```

6 Config JNDI Tomcat file context.xml
```xml
<Context>
    <ResourceLink name="jdbc/sqlserver"
                  global="jdbc/sqlserver"
                  auth="Container"
                  type="javax.sql.DataSource" />

    <ResourceLink name="jdbc/as400"
                  global="jdbc/as400"
                  auth="Container"
                  type="javax.sql.DataSource" />
</Context>
```
7 Config JNDI Tomcat file server.xml
```xml
<GlobalNamingResources>
    <Resource
            name="jdbc/sqlserver" auth="Container"
            type="javax.sql.DataSource"
            driverClassName="com.microsoft.sqlserver.jdbc.SQLServerDriver"
            url="jdbc:sqlserver://HOST;databaseName=NAME;encrypt=false"
            username="USER" password="PASSWORD"
            maxTotal="20" maxIdle="10" maxWaitMillis="-1"/>

    <Resource
            name="jdbc/as400" auth="Container"
            type="javax.sql.DataSource"
            driverClassName="com.ibm.as400.access.AS400JDBCDriver"
            url="jdbc:as400://HOST;sslConnection=false"
            username="USER" password="PASSWORD"
            maxTotal="20" maxIdle="10" maxWaitMillis="-1"/>
</GlobalNamingResources>
```
8 Create tables in SQL Server
- resources/db/log_output.sql
- resources/db/parameter.sql

## License

This project is the property of Bera-Group and Olimpica.