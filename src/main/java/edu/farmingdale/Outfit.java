package edu.farmingdale;

/**
 * class puts together a full outfit using a factory.
 * it doesn’t care about the exact types of clothes
 * it just uses the general interfaces (top, pants, shoes).
 *
 * this makes it easy to switch styles without changing this class.
 */


public class Outfit {

    private final Top top;
    private final Pants pants;
    private final Shoes shoes;




    /**
     * takes in a factory and uses it to create a matching fit.
     * if you pass a different factory you get a different type of style.
     *
     */

    public Outfit(GarmentFactory factory) {

        this.top   = factory.createTop();
        this.pants = factory.createPants();
        this.shoes = factory.createShoes();
    }

    /** prints out the outfit details */
    public void display() {

        System.out.println("=== Outfit ===");
        System.out.println(top.getDescription());
        System.out.println(pants.getDescription());
        System.out.println(shoes.getDescription());
        System.out.println();


    }
}