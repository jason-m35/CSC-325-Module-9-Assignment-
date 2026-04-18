package edu.farmingdale;

/**
 * professional top (dress top)
 */


class ProfessionalTop implements Top {

    @Override
    public String getDescription() {


        return "professional top: dress top";
    }
}

/**
 * professional pants ( dress pants)
 */


class ProfessionalPants implements Pants {

    @Override
    public String getDescription() {

        return "professional pants: dress pants";
    }
}

/**
 * professional shoes ( heels)
 */


class ProfessionalShoes implements Shoes {

    @Override
    public String getDescription() {

        return "Professional Shoes:  heels";
    }
}

// concrete factory for professional outfit

/**
 * this factory creates a full professional outfit
 */

public class ProfessionalGarmentFactory implements GarmentFactory {

    @Override
    public Top createTop() {

        return new ProfessionalTop();
    }

    @Override
    public Pants createPants() {

        return new ProfessionalPants();
    }

    @Override
    public Shoes createShoes() {

        return new ProfessionalShoes();
    }
}