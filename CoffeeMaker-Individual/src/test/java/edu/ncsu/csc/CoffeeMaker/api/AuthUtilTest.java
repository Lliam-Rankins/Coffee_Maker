package edu.ncsu.csc.CoffeeMaker.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.servlet.http.Cookie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import edu.ncsu.csc.CoffeeMaker.controllers.AuthUtil;
import edu.ncsu.csc.CoffeeMaker.models.User;
import edu.ncsu.csc.CoffeeMaker.services.UserService;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith ( SpringExtension.class )
class AuthUtilTest {
    @Autowired
    private UserService userService;

    @Test
    public void testHashPassword () {
        final User user = new User();
        user.setId( (long) 1 );
        final String hashedPass = AuthUtil.hashPassword( user, "CorrectHorseBatteryStaple" );
        assertEquals( "u84JK/NMh2dfkkChFwju5LYJ5kiyGw/n6DwqUFcP10U=", hashedPass );
    }

    @Test
    public void testValidatePassword () {
        final User user = new User();
        user.setId( (long) 1 );
        user.setPassword( "u84JK/NMh2dfkkChFwju5LYJ5kiyGw/n6DwqUFcP10U=" );

        assertTrue( AuthUtil.validatePassword( user, "CorrectHorseBatteryStaple" ) );
        assertFalse( AuthUtil.validatePassword( user, "wrong" ) );
    }

    @Test
    public void testBakeCookie () {
        final User user = new User();
        user.setId( (long) 1 );
        final Cookie cookie = AuthUtil.bakeCookie( user );
        assertEquals( "Auth", cookie.getName() );
        assertEquals( true, cookie.isHttpOnly() );
        assertEquals( "UserID:1;we2U57UZlcdl5J1ZKLz73e35/JNeC2WMvIq6ziNNo/k=", cookie.getValue() );
    }

    @Test
    @Transactional
    public void testGetUserFromCookie () {
        final User user = new User();
        user.setUsername( "User01" );
        userService.save( user );
        final Cookie cookie = AuthUtil.bakeCookie( user );
        assertEquals( "User01", AuthUtil.getUserFromCookie( cookie.getValue(), userService ).getUsername() );
        assertEquals( null,
                AuthUtil.getUserFromCookie( "User:" + user.getId().toString() + ";invalidsignature", userService ) );
    }
}
