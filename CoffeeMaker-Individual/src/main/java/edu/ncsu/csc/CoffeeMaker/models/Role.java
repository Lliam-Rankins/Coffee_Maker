package edu.ncsu.csc.CoffeeMaker.models;

import java.io.Serializable;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;

public class Role extends DomainObject {

    /** Role id */
    @Id
    @GeneratedValue
    private Long    roleID;

    /** Name of the Role **/
    private String  roleName;

    /** If the Role can make coffee **/
    private Boolean makeCoffee;

    /** If the Role can add ingredients **/
    private Boolean addIngredients;

    /** If the Role can add ingredient type **/
    private Boolean addIngredientType;

    /** If the Role can add staff accounts **/
    private Boolean addStaffAccount;

    public Role () {
        this.roleName = null;
        this.makeCoffee = null;
        this.addIngredients = null;
        this.addIngredientType = null;
        this.addStaffAccount = null;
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
    public Boolean getMakeCoffee () {
        return makeCoffee;
    }

    /**
     * @param makeCoffee
     *            the makeCoffee to set
     */
    public void setMakeCoffee ( final Boolean makeCoffee ) {
        this.makeCoffee = makeCoffee;
    }

    /**
     * @return the addIngredients
     */
    public Boolean getAddIngredients () {
        return addIngredients;
    }

    /**
     * @param addIngredients
     *            the addIngredients to set
     */
    public void setAddIngredients ( final Boolean addIngredients ) {
        this.addIngredients = addIngredients;
    }

    /**
     * @return the addIngredientType
     */
    public Boolean getAddIngredientType () {
        return addIngredientType;
    }

    /**
     * @param addIngredientType
     *            the addIngredientType to set
     */
    public void setAddIngredientType ( final Boolean addIngredientType ) {
        this.addIngredientType = addIngredientType;
    }

    /**
     * @return the addStaffAccount
     */
    public Boolean getAddStaffAccount () {
        return addStaffAccount;
    }

    /**
     * @param addStaffAccount
     *            the addStaffAccount to set
     */
    public void setAddStaffAccount ( final Boolean addStaffAccount ) {
        this.addStaffAccount = addStaffAccount;
    }

    @Override
    public Serializable getId () {
        // TODO Auto-generated method stub
        return null;
    }

}
