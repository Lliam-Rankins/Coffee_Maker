package edu.ncsu.csc.CoffeeMaker.security;

import java.security.Principal;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class SecurityUtil {
    public static boolean hasAuthority ( final Principal p, final String authority ) {
        final var token = (UsernamePasswordAuthenticationToken) p;
        for ( final GrantedAuthority a : token.getAuthorities() ) {
            if ( authority.equals( a.getAuthority() ) ) {
                return true;
            }
        }

        return false;
    }
}
