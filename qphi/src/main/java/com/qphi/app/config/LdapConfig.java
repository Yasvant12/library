package com.qphi.app.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;

@Configuration
public class LdapConfig {

    @Value("${ldap.url}")
    private  String url;

    @Value("${ldap.user.adminBase}")
    private  String adminBase;

    @Value("${ldap.user.searchBase}")
    private  String searchBase;

    @Value("${ldap.user.adminPassword}")
    private  String password;

    @Bean
    public LdapContextSource userContextSource() {
        LdapContextSource contextSource = new LdapContextSource();
        contextSource.setUrl(url);
        contextSource.setBase(searchBase);
        contextSource.setUserDn(adminBase);
        contextSource.setPassword(password);
        contextSource.setReferral("follow");
        return contextSource;
    }

    @Bean
    public LdapTemplate usersLdapTemplate() {
        return new LdapTemplate(userContextSource());
    }

    @Bean
    public LdapContextSource contextSource() {
        LdapContextSource contextSource = new LdapContextSource();
        contextSource.setUrl(url);  // Update with your LDAP URL
        contextSource.setBase("dc=airlock,dc=org");  // Update with your LDAP base DN
        contextSource.setUserDn(adminBase);  // Update with your admin DN
        contextSource.setPassword(password);  // Update with your admin password
        return contextSource;
    }

    @Bean
    public LdapTemplate ldapTemplate() {
        return new LdapTemplate(contextSource());
    }
}
