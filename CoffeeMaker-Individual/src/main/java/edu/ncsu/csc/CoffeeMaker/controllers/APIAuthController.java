package edu.ncsu.csc.CoffeeMaker.controllers;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.ncsu.csc.CoffeeMaker.models.User;
import edu.ncsu.csc.CoffeeMaker.services.RoleService;
import edu.ncsu.csc.CoffeeMaker.services.UserService;

/**
 * Handles sign in/sign up/getting the current user's information.
 *
 * These resources were used when creating this class: -
 * https://attacomsian.com/blog/cookies-spring-boot
 *
 * @author Deci Horine
 */
@SuppressWarnings ( { "unchecked", "rawtypes" } )
@RestController
public class APIAuthController extends APIController {

    /**
     * IngredientService object that is autowired in by Spring to allow for
     * manipulating the Ingredient model
     */
    @Autowired
    private UserService userService;

    /**
     * Used to find the customer role for newly signed up users
     */
    @Autowired
    private RoleService roleService;

    /**
     * Attempt to sign in as a user
     *
     * @param user
     *            the user object used to get the username and plaintext
     *            password
     * @param res
     *            used to set the auth cookie
     * @return a ResponseEntity with a cookie and/or the status
     */
    @PostMapping ( BASE_PATH + "/auth/signin" )
    public ResponseEntity signIn ( @RequestBody User user, HttpServletResponse res ) {
        final User dbUser = userService.findByName( user.getUsername() );
        if ( dbUser == null ) {
            return new ResponseEntity( "No user with the name " + user.getUsername() + " found.",
                    HttpStatus.NOT_FOUND );
        }

        if ( !AuthUtil.validatePassword( dbUser, user.getPassword() ) ) {
            return new ResponseEntity( "Incorrect password for " + user.getUsername() + ".", HttpStatus.UNAUTHORIZED );
        }

        res.addCookie( AuthUtil.bakeCookie( dbUser ) );
        return new ResponseEntity( HttpStatus.ACCEPTED );
    }

    /**
     * Sign up as a customer. This is distinct from APIUserController's POST
     * mapping since it requires no authentication and forces the newly-created
     * user into the customer role.
     *
     * @param user
     *            The user object that will be created.
     * @param res
     *            used to set the cookie
     * @return
     */
    @PostMapping ( BASE_PATH + "/auth/signup" )
    public ResponseEntity signUp ( @RequestBody User user, HttpServletResponse res ) {
        final User dbUser = userService.findByName( user.getUsername() );
        if ( dbUser != null ) {
            return new ResponseEntity( "The username " + user.getUsername() + " has already been used.",
                    HttpStatus.BAD_REQUEST );
        }
        if ( user.getUsername().length() == 0 ) {
            return new ResponseEntity( errorResponse( "User cannot have an empty username" ), HttpStatus.BAD_REQUEST );
        }
        if ( user.getPassword().length() == 0 ) {
            return new ResponseEntity( errorResponse( "User cannot have an empty password" ), HttpStatus.BAD_REQUEST );
        }

        // Since both the user and the password have to be changed from the
        // passed object, just create a new user
        final User newDBUser = new User();
        newDBUser.setUsername( user.getUsername() );
        newDBUser.setRole( roleService.findByName( "Customer" ) );

        // Save so this user can have an ID before trying to hash the password
        userService.save( newDBUser );
        newDBUser.setPassword( AuthUtil.hashPassword( newDBUser, user.getPassword() ) );
        userService.save( newDBUser );

        // Give the user a sign in cookie
        res.addCookie( AuthUtil.bakeCookie( dbUser ) );
        return new ResponseEntity( user, HttpStatus.OK );
    }

    /**
     * Get the user object of the currently signed-in user.
     *
     * @param authCookie
     *            used to authenticate the user
     * @return a response entity with the current user's object
     */
    @GetMapping ( BASE_PATH + "/auth/current" )
    public ResponseEntity getCurrentUser ( @CookieValue ( value = "Auth", defaultValue = "" ) String authCookie ) {
        final User self = AuthUtil.getUserFromCookie( authCookie, userService );
        if ( self == null ) {
            return new ResponseEntity( "Not logged in", HttpStatus.UNAUTHORIZED );
        }

        return new ResponseEntity( self.toJson(), HttpStatus.OK );
    }
}
