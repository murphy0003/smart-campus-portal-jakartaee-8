
package com.sm.config;
import javax.enterprise.context.ApplicationScoped;
import javax.security.enterprise.authentication.mechanism.http.CustomFormAuthenticationMechanismDefinition;
import javax.security.enterprise.authentication.mechanism.http.LoginToContinue;
import javax.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;
import javax.security.enterprise.identitystore.Pbkdf2PasswordHash;

@ApplicationScoped
// 1. Define the Login Logic 
@CustomFormAuthenticationMechanismDefinition(
    loginToContinue = @LoginToContinue(
        loginPage = "/login.xhtml",
        useForwardToLogin = false
    )
)
// 2. Define the Database Connection 
@DatabaseIdentityStoreDefinition(
    dataSourceLookup = "java:jboss/datasources/ExampleDS", // Matches standalone.xml
    callerQuery = "SELECT passwordHash FROM users WHERE username = ?", 
    groupsQuery = "SELECT role FROM users WHERE username = ?",
    hashAlgorithm = Pbkdf2PasswordHash.class, // Secure password hashing
    priority = 10
)
public class SecurityConfig {
}
