package edu.ncsu.csc.CoffeeMaker.unit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import edu.ncsu.csc.CoffeeMaker.TestConfig;
import edu.ncsu.csc.CoffeeMaker.models.Role;
import edu.ncsu.csc.CoffeeMaker.services.RoleService;

/**
 * Tests the RoleTest object
 *
 * @author Nathan Tucker (nctucker)
 */
@ExtendWith ( SpringExtension.class )
@EnableAutoConfiguration
@SpringBootTest ( classes = TestConfig.class )
public class RoleTest {

    @Autowired
    private RoleService rService;

    @BeforeEach
    public void setup () {
        rService.deleteAll();
    }

    @Test
    public void testRole () {

        final Role r1 = new Role();

        r1.setAddIngredients( true );
        r1.setAddIngredientType( true );
        r1.setAddStaffAccount( true );
        r1.setMakeCoffee( true );
        r1.setRoleName( "Manager" );

        assertNotNull( r1 );
        assertTrue( r1.getAddIngredients() );
        assertTrue( r1.getAddIngredientType() );
        assertTrue( r1.getAddStaffAccount() );
        assertTrue( r1.getMakeCoffee() );
        assertEquals( "Manager", r1.getRoleName() );

        r1.setAddIngredients( false );
        r1.setAddIngredientType( false );
        r1.setAddStaffAccount( false );
        r1.setMakeCoffee( false );
        r1.setRoleName( "Customer" );

        assertNotNull( r1 );
        assertFalse( r1.getAddIngredients() );
        assertFalse( r1.getAddIngredientType() );
        assertFalse( r1.getAddStaffAccount() );
        assertFalse( r1.getMakeCoffee() );
        assertEquals( "Customer", r1.getRoleName() );

    }

}
