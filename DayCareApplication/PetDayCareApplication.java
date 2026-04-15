import exception.DogAlreadyCheckedInException;
import exception.DogNotCheckedInException;
import exception.DogNotFoundException;
import model.ActivityType;
import model.DayCare;
import model.Dog;
import model.Staff;
import service.DayCareService;

import java.util.ArrayList;
import java.util.Arrays;

public class PetDayCareApplication {
    public static void main(String[] args) {
        DayCare dayCare = new DayCare(
        new ArrayList<>(
            Arrays.asList(
                new Dog(1, "Thor", "Golden Retriever", "White Gold"),
                new Dog(2, "Max", "Country model.Dog", "Black"),
                new Dog(3, "Lucy", "Shitzu", "Brown"),
                new Dog(4, "Buzz", "German Sheperd", "White"),
                new Dog(5, "Blacky", "Labrador Retriever", "Black"),
                new Dog(6, "Tommy", "Dobberman", "Black & White"),
                new Dog(7, "Cookie", "Golden Retriever", "Gold")
            )
        ),
        new ArrayList<>(
            Arrays.asList(
                new Staff(1, "Hema", 23),
                new Staff(2, "Shalini",21),
                new Staff(3, "Mukunth", 34),
                new Staff(4, "Gowtham", 30)
            )
        )
        );

        DayCareService dayCareService = new DayCareService(dayCare);
        try{
            System.out.println(dayCareService.checkIn(1));
//            System.out.println(dayCareService.checkOut(2));
//            System.out.println(dayCareService.checkIn(1));
            System.out.println(dayCareService.logActivity(1, ActivityType.PLAY, 1, "Played for an hour in the park."));
            System.out.println(dayCareService.logActivity(1, ActivityType.BATH, 2, "Took Bath after a dirty play session."));
//            System.out.println(dayCareService.listDogs());
            System.out.println(dayCareService.checkOut(1));
            System.out.println(dayCareService.logActivity(2, ActivityType.BATH, 2, "Took Bath after a dirty play session."));
        }
        catch(DogAlreadyCheckedInException | DogNotCheckedInException | DogNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("Unexpected error");
        }
    }
}