/*7. Hotel Occupancy
A hotel’s occupancy rate is calculated as follows:
Occupancy rate = Number of rooms occupied  /
Total number of rooms
Write a program that calculates the occupancy rate for each
floor of a hotel. The program should start by asking for
the number of floors in the hotel.
A loop should then iterate once for each floor.
During each iteration, the loop should ask the user for
the number of rooms on the floor and the number of them
that are occupied. After all the iterations, the program
should display the number of rooms the hotel has,
 the number of them that are occupied,
the number that are vacant, and the occupancy rate for the hotel.
Input Validation: Do not accept a value less than 1 for
the number of floors. Do not accept a number less than 
10 for the number of rooms on a floor.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class HotelOccupancy {
    public static void main(String[] args){
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //asking for hotel floor numbers
        System.out.print("Enter the number of hotel floors: ");
        int numberOfFloors = keyboard.nextInt();

        //validating hotel floor numbers
        while (numberOfFloors < 1){
            System.out.print("Number of hotel floors should be " +
                    "at least one.\nEnter the number of hotel " +
                    "floors: ");
            numberOfFloors = keyboard.nextInt();
        }

        //setting total rooms and occupied rooms to zero
        int totalRooms = 0, totalOccupiedRooms = 0;

        //looping once for each floor
        for (int floor = 1; floor <= numberOfFloors; floor++){
            //number of rooms on the floor
            System.out.print("Enter the number of rooms on " +
                    "floor " + floor + ": " );
            int numberOfRooms = keyboard.nextInt();

            //validate the rooms
            while (numberOfRooms < 10){
                System.out.print("Number of hotel rooms on the " +
                        "floor should be at least 10. " +
                        "\nEnter the number of rooms on floor: ");

                numberOfRooms = keyboard.nextInt();
            }

            //asking for occupied rooms
            System.out.print("Enter the number of rooms " +
                    "occupied on hotel floor " + floor + ": ");
            int occupiedRooms = keyboard.nextInt();

            //validating occupied rooms
            while (occupiedRooms > numberOfRooms){
                System.out.print("Occupied rooms cannot be " +
                        "greater than number of rooms. " +
                        "\nEnter the number of rooms " +
                        "occupied on hotel floor " + floor + ": ");
                occupiedRooms = keyboard.nextInt();
            }

            //adding rooms to total rooms
            totalRooms += numberOfRooms;

            //adding occupied rooms
            totalOccupiedRooms += occupiedRooms;
        }

        //vacant rooms calculations
        int vacant = totalRooms - totalOccupiedRooms;

        //occupancy rate calculations
        double occupancyRate = (double) totalOccupiedRooms /
                totalRooms;

        //result display
        System.out.println("Number of rooms the hotel " +
                "has is " + totalRooms);
        System.out.println("Number of hotel rooms " +
                "occupied is " + totalOccupiedRooms);
        System.out.println("Number of vacant hotel rooms " +
                "is " + vacant);
        System.out.printf("Occupancy rate: %.2f%%%n",
                occupancyRate * 100);
    }
}
