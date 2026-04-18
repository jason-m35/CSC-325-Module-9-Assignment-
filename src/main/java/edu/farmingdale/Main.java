package edu.farmingdale;
// driver Class


 //tests the abstract Factory by creating one outfit per variant.
 //client code (main) only changes which factory it passes in
 //it never touches the product classes directly. adding a new variant such as athltic would require zero changes here.

public class Main {

    public static void main(String[] args) {



        // test 1: professional outfit
        System.out.println("--- Professional Variant ---");

        GarmentFactory professionalFactory = new ProfessionalGarmentFactory();
        Outfit professionalOutfit = new Outfit(professionalFactory);
        professionalOutfit.display();

        // test 2: Casual outfit
        System.out.println("--- Casual Variant ---");

        GarmentFactory casualFactory = new CasualGarmentFactory();
        Outfit casualOutfit = new Outfit(casualFactory);
        casualOutfit.display();

        // test 3: party outfit
        System.out.println("--- Party Variant ---");


        GarmentFactory partyFactory = new PartyGarmentFactory();
        Outfit partyOutfit = new Outfit(partyFactory);
        partyOutfit.display();


    }
}
