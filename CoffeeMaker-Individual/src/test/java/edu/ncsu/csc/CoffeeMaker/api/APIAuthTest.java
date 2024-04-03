package edu.ncsu.csc.CoffeeMaker.api;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import javax.servlet.http.Cookie;
import javax.transaction.Transactional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import edu.ncsu.csc.CoffeeMaker.controllers.AuthUtil;
import edu.ncsu.csc.CoffeeMaker.models.User;
import edu.ncsu.csc.CoffeeMaker.services.RoleService;
import edu.ncsu.csc.CoffeeMaker.services.UserService;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith ( SpringExtension.class )
class APIAuthTest {
    /**
     * MockMvc uses Spring's testing framework to handle requests to the REST
     * API
     */
    private MockMvc               mvc;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private UserService           userService;

    @Autowired
    private RoleService           roleService;

    /**
     * Sets up the tests.
     */
    @BeforeEach
    public void setup () {
        mvc = MockMvcBuilders.webAppContextSetup( context ).build();

        userService.deleteAll();

    }

    @Test
    @Transactional
    public void testSignUp () {
        /* Tests a recipe with a duplicate name to make sure it's rejected */

        Assertions.assertEquals( 0, userService.findAll().size(), "There should be no Users in the CoffeeMaker" );
        final User user1 = new User();
        user1.setUsername( "user01" );
        user1.setPassword( "CorrectHorseBatteryStaple" );

        try {
            mvc.perform(
                    post( "/api/v1/auth/signup" ).contentType( MediaType.APPLICATION_JSON ).content( user1.toJson() ) )
                    .andExpect( status().isOk() );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }

        Assertions.assertEquals( 1, userService.findAll().size(), "There should only one user in the CoffeeMaker" );

        final User dbUser = userService.findByName( "user01" );
        assertNotNull( dbUser );
        assertEquals( "u84JK/NMh2dfkkChFwju5LYJ5kiyGw/n6DwqUFcP10U=", dbUser.getPassword() );
    }

    @Test
    @Transactional
    public void testSignIn () {
        final User dbUser = new User();
        dbUser.setUsername( "user01" );
        dbUser.setPassword( "u84JK/NMh2dfkkChFwju5LYJ5kiyGw/n6DwqUFcP10U=" );
        userService.save( dbUser );

        final User user1 = new User();
        user1.setUsername( "user01" );
        user1.setPassword( "CorrectHorseBatteryStaple" );

        try {
            mvc.perform(
                    post( "/api/v1/auth/signin" ).contentType( MediaType.APPLICATION_JSON ).content( user1.toJson() ) )
                    .andExpect( status().isOk() );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }

        user1.setPassword( "incorrect" );
        try {
            mvc.perform(
                    post( "/api/v1/auth/login" ).contentType( MediaType.APPLICATION_JSON ).content( user1.toJson() ) )
                    .andExpect( status().is4xxClientError() );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }
    }

    @Test
    @Transactional
    public void testCurrentUser () {
        final User dbUser = new User();
        dbUser.setUsername( "user01" );
        dbUser.setPassword( "u84JK/NMh2dfkkChFwju5LYJ5kiyGw/n6DwqUFcP10U=" );
        userService.save( dbUser );
        final Cookie c = AuthUtil.bakeCookie( dbUser );
        try {
            final var res = mvc
                    .perform( get( "/api/v1/auth/current" ).contentType( MediaType.APPLICATION_JSON ).cookie( c ) )
                    .andExpect( status().isOk() ).andReturn();
            assertTrue( res.getResponse().getContentAsString().contains( "user01" ) );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }
    }
}
