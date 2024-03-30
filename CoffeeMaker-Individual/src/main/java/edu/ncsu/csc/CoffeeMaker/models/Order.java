package edu.ncsu.csc.CoffeeMaker.models;

import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

/**
 * @author cpcours2
 */
@Entity
public class Order extends DomainObject {

    /** Order id */
    @Id
    @GeneratedValue
    private Long   id;

    /** Order status */
    private String status;

    /** Recipe ordered */
    @ManyToOne
    private Recipe recipe;

    public Order () {
        this.status = "";
        this.recipe = null;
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

    public Recipe getRecipe () {
        return recipe;
    }

    public void setRecipe ( final Recipe recipe ) {
        this.recipe = recipe;
    }

    public String getStatus () {
        return status;
    }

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
        final Order other = (Order) obj;
        return Objects.equals( id, other.id ) && Objects.equals( recipe, other.recipe )
                && Objects.equals( status, other.status );
    }

}
