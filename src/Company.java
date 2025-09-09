import java.util.Arrays;
/**
 * Project 3
 * This is a very tough project, it is about how to use
 * a series of tools in different class to read the txt file,
 * and finally generate the report files.
 * It spends me a week to finish, rewriting this program for at least 5 times.
 * Finally, I am glad I can finish it.
 * Thank you for taking time to read this project.
 * @author Zihan Zhao
 * @version July 19, 2024
 */

public class Company extends Object {
    //Records data associated with an individual company.
    //Fields
    private String name; //The name of the company.
    private int[] prices; //The stock prices associated with the company.
    //Constructor
    public Company(String name, int[] prices) {
        //Construct a newly allocated Company object and instantiate the fields to the parameters.
        this.name = name;
        this.prices = prices;
    }

    //Methods

    public String getName() {
        return name;
    }

    public int[] getPrices() {
        return prices;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrices(int[] prices) {
        this.prices = prices;
    }

    public String toString() {
        return String.format( name + ":" + Arrays.toString( prices ) );
    }
}
