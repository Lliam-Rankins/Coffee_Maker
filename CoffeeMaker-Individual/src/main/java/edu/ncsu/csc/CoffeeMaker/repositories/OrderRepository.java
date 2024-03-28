package edu.ncsu.csc.CoffeeMaker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ncsu.csc.CoffeeMaker.models.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Finds a Order object with the provided id. Spring will generate code to
     * make this happen.
     *
     * @param id
     *            id of the order
     * @return Found recipe, null if none.
     */
    Order findById ( int id );

}
