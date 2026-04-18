package edu.farmingdale;
/**
 * abstract Factory: GarmentFactory
 * this interface declares the creation methods
 * the garment family (Top, Pants, Shoes). each concrete factory will
 * implement this to produce a matched fit.
 *
 */
public interface GarmentFactory {
    Top createTop();
    Pants createPants();
    Shoes createShoes();
}
