package edu.ncsu.csc.CoffeeMaker.api;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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

import edu.ncsu.csc.CoffeeMaker.models.Recipe;
import edu.ncsu.csc.CoffeeMaker.models.User;
import edu.ncsu.csc.CoffeeMaker.services.UserService;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith ( SpringExtension.class )
public class APIUserTest {

    /**
     * MockMvc uses Spring's testing framework to handle requests to the REST
     * API
     */
    private MockMvc               mvc;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private UserService           userService;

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
    public void testGetUsers () {
        final User user1 = new User();
        final User user2 = new User();
        final User user3 = new User();

        String res;
        try {
            // Try getting users
            res = mvc.perform( get( "/api/v1/users" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertTrue( res.contains( "123" ) );
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }

    }

    @Test
    @Transactional
    public void testGetUser () {
        final User user1 = new User();
        final User user2 = new User();
        final User user3 = new User();

        String res;
        try {
            // Try getting user1
            res = mvc.perform( get( "/api/v1/users/Jim" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            // Try getting user2
            res = mvc.perform( get( "/api/v1/users/Bob" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            // Try getting user3
            res = mvc.perform( get( "/api/v1/users/Joe" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            // Try getting user4
            res = mvc.perform( get( "/api/v1/users/Jane" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }
    }

    @Test
    @Transactional
    public void testPostUser () {
        final User user1 = new User();
        final User user2 = new User();
        final User user3 = new User();

        String res;
        try {
            // Try getting user1
            res = mvc.perform( get( "/api/v1/users/Jim" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            // Try getting user2
            res = mvc.perform( get( "/api/v1/users/Bob" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
            // Try getting user3
            res = mvc.perform( get( "/api/v1/users/Joe" ) ).andExpect( status().isOk() ).andReturn().getResponse()
                    .getContentAsString();
            assertTrue( res.contains( "123" ) );
            assertFalse( res.contains( "123" ) );
        }
        catch ( final Exception e ) {
            System.out.println( "STACK" );
            e.printStackTrace();
            fail( "Failed to make request" );
        }
    }

    @Test
    @Transactional
    public void testPutUser () {
        /* Tests a recipe with a duplicate name to make sure it's rejected */

        Assertions.assertEquals( 0, userService.findAll().size(), "There should be no Users in the CoffeeMaker" );
        final User user1 = new User();

        userService.save( user1 );

        final Recipe user2;
        mvc.perform( post( "/api/v1/users" ).contentType( MediaType.APPLICATION_JSON ).content( user2.toJson() ) )
                .andExpect( status().is4xxClientError() );

        Assertions.assertEquals( 1, userService.findAll().size(), "There should only one user in the CoffeeMaker" );
    }

    @Test
    @Transactional
    public void testDeleteUser () {

    }

}
