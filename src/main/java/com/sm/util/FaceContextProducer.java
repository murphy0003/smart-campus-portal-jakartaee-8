package com.sm.util;

import javax.enterprise.context.RequestScoped;
import javax.enterprise.inject.Produces;
import javax.faces.context.FacesContext;

public class FaceContextProducer {
    @Produces
    @RequestScoped 
    public FacesContext getFacesContext() {
        return FacesContext.getCurrentInstance();
    }
}

