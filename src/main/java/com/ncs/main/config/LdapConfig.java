package com.ncs.main.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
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

    @Value("${spring.ldap.urls}")
    private String ldapUrl;

    @Value("${spring.ldap.base}")
    private String baseDn;

    @Value("${spring.ldap.username}")
    private String adminDn;

    @Value("${spring.ldap.password}")
    private String adminPassword;

    @Bean
    public LdapContextSource ldapContextSource() {
        log.info("========== LDAP Context Source Configuration ==========");
        LdapContextSource contextSource = new LdapContextSource();
        log.info("LDAP URL      : {}", ldapUrl);
        contextSource.setUrl(ldapUrl);
        log.info("LDAP Base DN  : {}", baseDn);
        contextSource.setBase(baseDn);
        log.info("LDAP Admin DN : {}", adminDn);
        contextSource.setUserDn(adminDn);
        contextSource.setPassword(adminPassword);
        contextSource.afterPropertiesSet();
        log.info("LDAP Context Source created successfully.");
        return contextSource;
    }

    @Bean
    public AuthenticationManager ldapAuthenticationManager(
            LdapContextSource contextSource) {
        log.info("========== Creating LDAP Authentication Manager ==========");
        BindAuthenticator authenticator =
                new BindAuthenticator(contextSource);
        log.info("BindAuthenticator created.");
        FilterBasedLdapUserSearch userSearch =
                new FilterBasedLdapUserSearch(
                        "ou=people",
                        "(uid={0})",
                        contextSource
                );
        log.info("User Search Base : ou=people");
        log.info("User Search Filter : (uid={0})");
        authenticator.setUserSearch(userSearch);
        DefaultLdapAuthoritiesPopulator authoritiesPopulator =
                new DefaultLdapAuthoritiesPopulator(
                        contextSource,
                        null
                );
        log.info("Authorities Populator created (Group search disabled).");
        LdapAuthenticationProvider provider =
                new LdapAuthenticationProvider(
                        authenticator,
                        authoritiesPopulator
                );
        log.info("LDAP Authentication Provider created.");
        AuthenticationManager authenticationManager =
                new ProviderManager(provider);
        log.info("LDAP Authentication Manager created successfully.");

        return authenticationManager;
    }
}