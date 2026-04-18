package edu.farmingdale;

/**
 * party top (off shoulder top)
 */


class PartyTop implements Top {
    @Override
    public String getDescription() {

        return "party top: white off shoulder top";
    }


}

/**
 * party pants
 */


class PartyPants implements Pants {
    @Override
    public String getDescription() {


        return "party pants: checkered pants";
    }

}


/**
 * party shoes (glitter boots)
 */


class PartyShoes implements Shoes {
    @Override
    public String getDescription() {
        return "party shoes: glittery boots";
    }
}

// concrete factory for party outfit

/**
 * this factory creates a full party outfit
 */


public class PartyGarmentFactory implements GarmentFactory {

    @Override
    public Top createTop() {
        return new PartyTop();
    }

    @Override
    public Pants createPants() {
        return new PartyPants();
    }

    @Override
    public Shoes createShoes() {
        return new PartyShoes();
    }
}
