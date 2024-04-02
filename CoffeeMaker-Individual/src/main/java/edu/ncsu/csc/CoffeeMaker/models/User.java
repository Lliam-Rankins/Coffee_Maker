package edu.ncsu.csc.CoffeeMaker.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.validation.constraints.Min;

/**
 * Recipe for the coffee maker. Recipe is tied to the database using Hibernate
 * libraries. See RecipeRepository and RecipeService for the other two pieces
 * used for database support.
 *
 * @author Kai Presler-Marshall
 */
@Entity
public class User extends DomainObject {

    /** user id */
    @Id
    @GeneratedValue
    private Long               userId;

    /** User username */
    private String             name;

    /** Recipe price */
    @Min ( 0 )
    private String             password;

    @ManyToOne
    private Role               role;

    /** List of ingredients in the recipe. **/
    @OneToMany ( cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true, mappedBy = "user" )
    private final List<Orders> o;

    /**
     * Creates a default recipe for the coffee maker.
     */
    public User () {
        this.o = new ArrayList<Orders>();
    }

    /**
     * Get the ID of the Recipe
     *
     * @return the ID
     */
    @Override
    public Long getId () {
        return userId;
    }

    /**
     * Set the ID of the Recipe (Used by Hibernate)
     *
     * @param id
     *            the ID
     */
    @SuppressWarnings ( "unused" )
    private void setId ( final Long id ) {
        this.userId = id;
    }

    /**
     * Sets the recipe name.
     *
     * @param name
     *            The name to set.
     */
    public void setName ( final String name ) {
        this.name = name;
    }

    @Override
    public String toString () {
        return "" + userId + "," + name + "," + role.getRoleName() + "," + o;
    }

    public List<Orders> getOrders () {
        return o;
    }

    public Role getRole () {
        return role;
    }

    public void setRole ( final Role role ) {
        this.role = role;
    }

    public Orders orderCoffee ( final Recipe recipe ) {
        final Orders ret = new Orders( recipe, "Preparing" );
        o.add( ret );
        return ret;
    }

    @Override
    public int hashCode () {
        return Objects.hash( name, o, password, role, userId );
    }

    @Override
    public boolean equals ( final Object obj ) {
        if ( this == obj ) {
            return true;
        }
        if ( obj == null ) {
            return false;
        }
        if ( getClass() != obj.getClass() ) {
            return false;
        }
        final User other = (User) obj;
        return Objects.equals( name, other.name ) && Objects.equals( o, other.o )
                && Objects.equals( password, other.password ) && Objects.equals( role, other.role )
                && Objects.equals( userId, other.userId );
    }

}
