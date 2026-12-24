package Java_Fundamentals;

/*suppose a retail business sells an item
that is regularly priced at $59, and is planning to have a sale
where the item’s price will be reduced by 20 percent.
You have been asked to write a program to calculate the sale price
of the item.
To determine the sale price you perform two calculations:
• First, you get the amount of the discount,
which is 20 percent of the item’s regular price.
• Second, you subtract the discount amount from
the item’s regular price. This gives you the sale price.
* */
public class Discount {
    public static void main(String[] args){
        double regularPrice = 59,
                discountPercentage = 0.2,
                salePrice, discount;

        discount = regularPrice * discountPercentage;
        salePrice = regularPrice - discount;

        System.out.println("Regular Price: $" + regularPrice);
        System.out.println("Discount amount: $" + discount);
        System.out.println("Sales Price: $" + salePrice);
    }
}
