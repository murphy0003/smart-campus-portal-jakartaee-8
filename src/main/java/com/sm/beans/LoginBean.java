package com.sm.beans;

import com.sm.model.User;
import java.io.IOException;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.security.enterprise.AuthenticationStatus;
import javax.security.enterprise.SecurityContext;
import javax.security.enterprise.credential.UsernamePasswordCredential;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Named("loginbean")
@RequestScoped
public class LoginBean {

    private String username;

    private String password;

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password;}
    @Inject
    private UserSessionBean userSession; // <--- Inject the Session Bean

    @Inject
    private SecurityContext securityContext;
    
    @PersistenceContext(unitName = "my-Unit")
    private EntityManager em;

    @Inject
    private FacesContext facesContext;

    public void login() throws IOException {
        
        // 1. Authenticate with WildFly
        HttpServletRequest request = (HttpServletRequest) facesContext.getExternalContext().getRequest();
        HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();
        UsernamePasswordCredential credential = new UsernamePasswordCredential(username, password);
        
        AuthenticationStatus status = securityContext.authenticate(request, response, 
            javax.security.enterprise.authentication.mechanism.http.AuthenticationParameters.withParams().credential(credential));

        if (status.equals(AuthenticationStatus.SUCCESS)) {
            ExternalContext ec = facesContext.getExternalContext();

            // 2. CRITICAL FIX: Fetch the User object and save it to Session
            // We use the username to find the full record in the DB
            

            // 3. Redirect based on Role
            if (securityContext.isCallerInRole("ADMIN")) {
                ec.redirect(ec.getRequestContextPath() + "/admin/dashboard.xhtml");
            } else if (securityContext.isCallerInRole("STUDENT")) {
                ec.redirect(ec.getRequestContextPath() + "/student/student.xhtml");
            } else {
                ec.redirect(ec.getRequestContextPath() + "/faculty/faculty.xhtml");
            }
        } else {
            facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login Failed", "Invalid credentials"));
        }
    }

    public String logout() {
        // Clean up the session bean
        userSession.logout();
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }
}