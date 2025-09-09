import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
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

public class Validator extends Object {
    //This class will be used to validate the data stored in the input log file.
    //Methods:
    public static int checkPrice(int price) throws InvalidPriceException {
        //If the price is greater than or equal to 0, return the price.
        if (price >= 0) {
            return price;
        } else {
            throw new InvalidPriceException( String.format( "Invalid Price Format: %d", price ) );
        }
        //Otherwise, throw an InvalidPriceException with message
        // "Invalid Price Format: [price]".
    }
    public static int checkValueFormat(String line, String valueType)  throws WrongFormatException, IOException {
        //Check the given line to ensure it meets the standards of the input file.

        //use scanner to check
        //The valueType parameter refers to one of three options:
        // "MaxValue", "MinValue", "CompanyNumberValue".
        //line:  Max:100
        // line: Min:10
        //CompanyNumber:5
        if (valueType.equals("Max"  )) { //equals or contains??????
            return Integer.parseInt( line.replace( "Max:" , "") );
        } else if (valueType.equals( "Min" )) {
            return Integer.parseInt( line.replace( "Min:", "" ) );
        } else if (valueType.equals( "CompanyNumber" )) {
            return Integer.parseInt( line.replace( "CompanyNumber:", "" ) );
        } else {
            throw new WrongFormatException( String.format( "Invalid %s error" , valueType) );
        }

        //If the line does not meet the standard set in the template for the given valueType,
        // throw a "WrongFormatException" with the message "Invalid [valueType] error".

        //If the line is correct, return the processed value.
        //For example, given the line "Max:1000" and "MaxValue" as the valueType, return 1000.

    }

    public static void checkFile(String fileName) throws FileNotFoundException {
        //If the given file does not exist,
        // then throw a FileNotFoundException with the message "File: [fileName] is invalid".
        if (fileName == null || fileName.isEmpty()) {
            throw new FileNotFoundException( "There is no file provided!" );
        }
        File file = new File( fileName );
        if (!file.exists()) {
            throw new FileNotFoundException(String.format( "File: %s is invalid" , fileName));
        }
    }


}
