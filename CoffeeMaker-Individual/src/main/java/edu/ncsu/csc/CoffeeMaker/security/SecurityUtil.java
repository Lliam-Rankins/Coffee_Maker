package edu.ncsu.csc.CoffeeMaker.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * A collection of security-related functions
 *
 * @author Deci Horine
 */
public class SecurityUtil {
    /**
     * Check if the current requestee has a certain authority.
     * This guide was used during development:
     * https://www.baeldung.com/get-user-in-spring-security
     *
     * @param authority
     *            the authority to check
     * @return true if that user has the given authority
     */
    public static boolean hasAuthority ( final String authority ) {
        final Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        for ( final GrantedAuthority a : auth.getAuthorities() ) {
            if ( authority.equals( a.getAuthority() ) ) {
                return true;
            }
        }

        return false;
    }
}
