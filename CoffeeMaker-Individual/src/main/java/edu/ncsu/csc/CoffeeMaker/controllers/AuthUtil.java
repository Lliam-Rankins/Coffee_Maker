package edu.ncsu.csc.CoffeeMaker.controllers;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.servlet.http.Cookie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Base64Utils;

import edu.ncsu.csc.CoffeeMaker.models.Role;
import edu.ncsu.csc.CoffeeMaker.models.User;
import edu.ncsu.csc.CoffeeMaker.services.RoleService;
import edu.ncsu.csc.CoffeeMaker.services.UserService;

/**
 * A collection of utilities to handle password authentication and cookies.
 *
 * These resources were used when creating this class:
 * https://attacomsian.com/blog/cookies-spring-boot
 * https://www.baeldung.com/sha-256-hashing-java
 * https://stackoverflow.com/questions/2418485/how-do-i-convert-a-byte-array-to-base64-in-java
 */
public class AuthUtil {
    /** Role Service used to match new users with their role */
    @Autowired
    private static RoleService roleService;

    /** Secret key used to sign user cookies */
    private static String      SIGNING_KEY = "dsf3g90sgaf30bykj3js9ym3qclhpyo43sgjjw";

    /**
     * Compute the SHA-256 hash of a given string.
     *
     * @param input
     *            the string to hash
     * @return a base64 representation of that string's hash
     */
    private static String sha256Hash ( String input ) {
        MessageDigest digest;
        try {
            digest = MessageDigest.getInstance( "SHA-256" );
        }
        catch ( final NoSuchAlgorithmException e ) {
            return null;
        }
        final byte[] byteHash = digest.digest( input.getBytes( StandardCharsets.UTF_8 ) );
        return new String( Base64Utils.encode( byteHash ) );
    }

    /**
     * Given an Auth cookie string, verify its signature and find the user it
     * belongs to.
     *
     * @param cookie
     *            the string from the Auth cookie
     * @param userService
     *            the user service to look up users from
     * @return The user for this cookie, or null if something is wrong with the
     *         cookie (invalid signature, user doesn't exist, etc)
     */
    public static User getUserFromCookie ( String cookie, UserService userService ) {
        // Make sure this is actually an authentication cookie
        if ( !cookie.contains( ";" ) || !cookie.contains( ":" ) ) {
            return null;
        }

        // Check the signature
        final String hash = cookie.substring( cookie.lastIndexOf( ';' ) + 1 );
        final String data = cookie.substring( 0, cookie.lastIndexOf( ';' ) );
        if ( !sha256Hash( data + SIGNING_KEY ).equals( hash ) ) {
            return null;
        }

        // Try to find the user for this cookie
        long userID;
        try {
            userID = Long.parseLong( data.substring( cookie.lastIndexOf( ':' ) + 1 ) );
        }
        catch ( final NumberFormatException nfe ) {
            return null;
        }

        return userService.findById( userID );
    }

    /**
     * Bake an authentication cookie for a given user. This should only be done
     * AFTER the user has been successfully authenticated.
     *
     * @param user
     *            the user to bake the cookie for
     * @return a cookie containing the user's ID and a signature to verify this
     *         server created it
     */
    public static Cookie bakeCookie ( User user ) {
        final String userString = "UserID:" + user.getId().toString();
        final String hash = sha256Hash( userString + SIGNING_KEY );
        final Cookie c = new Cookie( "Auth", userString + ";" + hash );
        c.setHttpOnly( true );
        c.setMaxAge( 60 * 60 * 24 * 30 ); // Expire after one month
        return c;
    }

    /**
     * Check if a given plaintext password is valid for a given user
     *
     * @param user
     *            the user object from the database with a hashed password
     * @param password
     *            the given plaintext password
     * @return true if the given plaintext password is valid
     */
    public static boolean validatePassword ( User user, String password ) {
        final String hashedPassword = user.getPassword();
        final String givenPasswordHash = sha256Hash( password + user.getId().toString() );
        return hashedPassword.equals( givenPasswordHash );
    }

    /**
     * Hash a user's password and salt it using the user's ID
     *
     * @param user
     *            the user to use for the user ID salt
     * @param password
     *            the plaintext password to hash
     * @return a hashed password for that user
     */
    public static String hashPassword ( User user, String password ) {
        return sha256Hash( password + user.getId().toString() );
    }

    /**
     * Replace a user's current role object with the role of the same name from
     * the database
     *
     * @param user
     *            the user to edit
     * @return true if a matching role from the database was found
     */
    public static boolean setUserRole ( User user ) {
        final Role role = roleService.findByName( user.getRole().getRoleName() );
        if ( role == null ) {
            return false;
        }

        user.setRole( role );
        return true;
    }
}
