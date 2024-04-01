package edu.ncsu.csc.CoffeeMaker.models;

import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.google.gson.Gson;

/**
 * @author cpcours2
 */

@Entity
public class Orders extends DomainObject {

    /** Order id */
    @Id
    @GeneratedValue
    private Long   id;

    /** Order status */
    private String status;

    /** Recipe ordered */
    @ManyToOne
    private Recipe recipe;

    /** User that placed this order */
    @ManyToOne

    private User   user;

    public Orders () {
        super();
    }

    public Orders ( final Recipe r, final String status ) {
        super();
        this.recipe = r;
        this.status = status;
    }

    /**
     * Get the ID of the order
     *
     * @return the ID
     */
    @Override
    public Long getId () {
        return id;
    }

    /**
     * Set the ID of the order (Used by Hibernate)
     *
     * @param id
     *            the ID
     */
    @SuppressWarnings ( "unused" )
    private void setId ( final Long id ) {
        this.id = id;
    }

    /**
     * retrieve the current recipe in the order
     *
     * @return recipe
     */
    public Recipe getRecipe () {
        return recipe;
    }

    /**
     * Update the recipe in the order
     *
     * @param recipe
     */
    public void setRecipe ( final Recipe recipe ) {
        this.recipe = recipe;
    }

    /**
     * retrieve the status of an order
     *
     * @return status
     */
    public String getStatus () {
        return status;
    }

    /**
     * Set the status of an order
     *
     * @param status
     */
    public void setStatus ( final String status ) {
        this.status = status;
    }

    @Override
    public String toString () {
        return "Order: [id= " + id + ",status= " + status + ",recipe=" + recipe.getName() + "]\n" + "Recipe in Order: "
                + recipe.toString();

    }

    @Override
    public int hashCode () {
        return Objects.hash( id, recipe, status );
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
        final Orders other = (Orders) obj;
        return Objects.equals( id, other.id ) && Objects.equals( recipe, other.recipe )
                && Objects.equals( status, other.status );
    }

    /**
     * creates a json representation of an Ingredient
     *
     * @return the json string of the ingredient
     */
    public String toJson () {
        final Gson gson = new Gson();
        return gson.toJson( this );
    }

}
