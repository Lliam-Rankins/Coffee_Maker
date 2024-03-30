package edu.ncsu.csc.CoffeeMaker.models;

import java.util.List;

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
    private Long        userId;

    /** User username */
    private String      name;

    /** Recipe price */
    @Min ( 0 )
    private String      password;

    @ManyToOne
    private Role        role;

    /** List of ingredients in the recipe. **/
    // @OneToMany ( cascade = CascadeType.ALL, fetch = FetchType.EAGER,
    // orphanRemoval = true, mappedBy = "User" )
    @OneToMany ( cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true )
    private List<Order> orders;

    /**
     * Creates a default recipe for the coffee maker.
     */
    public User () {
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
        return "" + userId + "," + name + "," + role + "," + orders;
    }

    public List<Order> getOrders () {
        return orders;
    }

    public Role getRole () {
        return role;
    }

    public void setRole ( final Role role ) {
        this.role = role;
    }

}
