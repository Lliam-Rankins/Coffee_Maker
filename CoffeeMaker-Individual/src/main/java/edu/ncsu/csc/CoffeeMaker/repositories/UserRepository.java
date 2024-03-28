package edu.ncsu.csc.CoffeeMaker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ncsu.csc.CoffeeMaker.models.User;

public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a User object with the provided name. Spring will generate code to
     * make this happen.
     *
     * @param name
     *            Name of the user
     * @return Found recipe, null if none.
     */
    User findByName ( String name );

}
