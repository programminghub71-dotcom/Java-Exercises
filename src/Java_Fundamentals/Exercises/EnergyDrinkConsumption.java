/*16. Energy Drink Consumption
A soft drink company recently surveyed 12,467 of its customers
and found that approximately 14 percent of those surveyed
purchase one or more energy drinks per week.
Of those customers who purchase energy drinks,
approximately 64 percent of them prefer citrus-flavored
energy drinks. Write a program that displays the following:
• The approximate number of customers in the survey
who purchase one or more energy drinks per week
• The approximate number of customers in the survey
who prefer citrus-flavored energy drinks
*/
package Java_Fundamentals.Exercises;

public class EnergyDrinkConsumption {
    public static void main(String[] args){
        final short customersSurveyed = 12467;
        final float energyDrinkPurchasedPerWeekSurveyed = 0.14f;
        final float citrusFlavoredEnergyDrinkPreferred = 0.64f;

        float energyDrinkCustomersPerWeek,
                citrusFlavoredEnergyDrinkCustomers;

        energyDrinkCustomersPerWeek = energyDrinkPurchasedPerWeekSurveyed *
                customersSurveyed;

        citrusFlavoredEnergyDrinkCustomers = citrusFlavoredEnergyDrinkPreferred *
                energyDrinkCustomersPerWeek;

        System.out.println("The approximate number of customers " +
                "in the survey who purchase one or more " +
                "energy drinks per week: " +
                energyDrinkCustomersPerWeek);

        System.out.println("The approximate number of customers " +
                "in the survey who prefer citrus-flavored " +
                "energy drinks: " +
                citrusFlavoredEnergyDrinkCustomers);
    }
}
