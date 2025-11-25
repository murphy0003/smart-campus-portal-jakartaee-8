FROM quay.io/wildfly/wildfly:26.1.2.Final-jdk11
COPY target/SmartCampus-portal.war /opt/jboss/wildfly/standalone/deployments/
