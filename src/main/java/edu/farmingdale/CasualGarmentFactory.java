package edu.farmingdale;

//casual top ( white long sleeve shirt).

class CasualTop implements Top {

    @Override
    public String getDescription() {

        return "casual top: white long sleeve shirt";
    }
}

//casual pants ( the grey joggers).

class CasualPants implements Pants {

    @Override
    public String getDescription() {

        return "casual pants: grey jogger";
    }
}

//casual shoes (e.g., white sneakers).

class CasualShoes implements Shoes {

    @Override
    public String getDescription() {
        return "casual shoes: white sneakers";
    }
}



// CasualGarmentFactory produces a complete, matched Casual outfit.

public class CasualGarmentFactory implements GarmentFactory {

    @Override
    public Top createTop() {
        return new CasualTop();
    }

    @Override
    public Pants createPants() {
        return new CasualPants();
    }

    @Override
    public Shoes createShoes() {
        return new CasualShoes();
    }
}
