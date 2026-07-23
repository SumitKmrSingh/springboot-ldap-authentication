package com.ncs.main.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.support.LdapContextSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.ldap.authentication.BindAuthenticator;
import org.springframework.security.ldap.authentication.LdapAuthenticationProvider;
import org.springframework.security.ldap.search.FilterBasedLdapUserSearch;
import org.springframework.security.ldap.userdetails.DefaultLdapAuthoritiesPopulator;

@Slf4j
@Configuration
public class LdapConfig {

    @Bean
    public LdapContextSource ldapContextSource() {
        log.info("Creating LDAP Context Source");
        LdapContextSource contextSource = new LdapContextSource();
        log.info("Configuring LDAP URL: ldap://localhost:8389");
        contextSource.setUrl("ldap://localhost:8389");
        log.info("Configuring LDAP Base DN: dc=ncs,dc=com");
        contextSource.setBase("dc=ncs,dc=com");

        // After this configuration is completed, it prepares the LDAP connection.
        contextSource.afterPropertiesSet();
        log.info("LDAP Context Source created successfully");
        return contextSource;
    }


    // This is the component responsible for checking the password
    @Bean
    public AuthenticationManager ldapAuthenticationManager(
            LdapContextSource contextSource) {
        log.info("Creating LDAP Authentication Manager");
        BindAuthenticator authenticator =
                new BindAuthenticator(contextSource);
        log.info("BindAuthenticator created");
        FilterBasedLdapUserSearch userSearch =
                new FilterBasedLdapUserSearch(
                        "ou=people",
                        "(uid={0})",
                        contextSource
                );
        log.info("LDAP User Search configured. Search Base: ou=people, Filter: (uid={0})");
        authenticator.setUserSearch(userSearch);
        log.info("User search configured with BindAuthenticator");
        DefaultLdapAuthoritiesPopulator authoritiesPopulator =
                new DefaultLdapAuthoritiesPopulator(
                        contextSource,
                        null
                );
        log.info("LDAP Authorities Populator created. Group search disabled");
        LdapAuthenticationProvider provider =
                new LdapAuthenticationProvider(
                        authenticator,
                        authoritiesPopulator
                );
        log.info("LDAP Authentication Provider created");
        AuthenticationManager authenticationManager =
                new ProviderManager(provider);
        log.info("LDAP Authentication Manager created successfully");
        return authenticationManager;
    }
}