package edu.ncsu.csc.CoffeeMaker.models;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Role extends DomainObject {

    /** Role id */
    @Id
    @GeneratedValue
    private Long    roleID;

    /** Name of the Role **/
    private String  roleName;

    /** If the Role can make coffee **/
    private boolean makeCoffee;

    /** If the Role can add ingredients **/
    private boolean addIngredients;

    /** If the Role can add ingredient type **/
    private boolean addIngredientType;

    /** If the Role can add staff accounts **/
    private boolean addStaffAccount;

    public Role () {
        this.roleName = null;
        this.makeCoffee = false;
        this.addIngredients = false;
        this.addIngredientType = false;
        this.addStaffAccount = false;
    }

    /**
     * @return the roleID
     */
    public Long getRoleID () {
        return roleID;
    }

    /**
     * @param roleID
     *            the roleID to set
     */
    public void setRoleID ( final Long roleID ) {
        this.roleID = roleID;
    }

    /**
     * @return the roleName
     */
    public String getRoleName () {
        return roleName;
    }

    /**
     * @param roleName
     *            the roleName to set
     */
    public void setRoleName ( final String roleName ) {
        this.roleName = roleName;
    }

    /**
     * @return the makeCoffee
     */
    public boolean getMakeCoffee () {
        return makeCoffee;
    }

    /**
     * @param makeCoffee
     *            the makeCoffee to set
     */
    public void setMakeCoffee ( final boolean makeCoffee ) {
        this.makeCoffee = makeCoffee;
    }

    /**
     * @return the addIngredients
     */
    public boolean getAddIngredients () {
        return addIngredients;
    }

    /**
     * @param addIngredients
     *            the addIngredients to set
     */
    public void setAddIngredients ( final boolean addIngredients ) {
        this.addIngredients = addIngredients;
    }

    /**
     * @return the addIngredientType
     */
    public boolean getAddIngredientType () {
        return addIngredientType;
    }

    /**
     * @param addIngredientType
     *            the addIngredientType to set
     */
    public void setAddIngredientType ( final boolean addIngredientType ) {
        this.addIngredientType = addIngredientType;
    }

    /**
     * @return the addStaffAccount
     */
    public boolean getAddStaffAccount () {
        return addStaffAccount;
    }

    /**
     * @param addStaffAccount
     *            the addStaffAccount to set
     */
    public void setAddStaffAccount ( final boolean addStaffAccount ) {
        this.addStaffAccount = addStaffAccount;
    }

    @Override
    public Serializable getId () {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int hashCode () {
        return Objects.hash( addIngredientType, addIngredients, addStaffAccount, makeCoffee, roleID, roleName );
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
        final Role other = (Role) obj;
        return addIngredientType == other.addIngredientType && addIngredients == other.addIngredients
                && addStaffAccount == other.addStaffAccount && makeCoffee == other.makeCoffee
                && Objects.equals( roleID, other.roleID ) && Objects.equals( roleName, other.roleName );
    }

}
