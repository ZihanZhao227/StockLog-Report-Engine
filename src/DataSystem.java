import java.io.*;
import java.util.*;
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
public class DataSystem {
    //1: cd "/Users/zhaozihan/Desktop/Summer 24 Purdue/CS 180 Summer/Project 3 Summer/src"
    //cd "/Users/zhaozihan/Desktop/Summer 24 Purdue/CS 180 Summer/Newproj3/src"
    //2: javac DataSystem.java
    //3: java DataSystem input0.txt input1.txt input2.txt

    public static void main(String[] args)  {

       //System.out.println ("args.length:" + args.length);

        //1. check the args[] valid or not
        if (args.length < 1) {
            System.out.println("You might forget to type the input.txt in command!");
            return;
        }
        clearReportFiles();

        // 2. use the loop to deal with the input0 1 2.txt
        // args is list [] so do not use arrayList
        //welcome to implement the rest of the main method
        //3. must receive the input file,

        for (String perFile : args) {
            //check the file valid or not!
            try {
                Validator.checkFile( perFile );
                processFile(perFile);



            } catch (NumberFormatException | ClassCastException | IOException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Error processing file " + perFile + ": " + e.getMessage());
            } catch (InvalidPriceException e) {
                System.err.println( e.getMessage() );
            } catch (WrongFormatException e) {
                //throw new RuntimeException ( e );
                System.out.println("Error processing file " + perFile + ": " + e.getMessage());
            } catch (Exception e) {
                throw new RuntimeException( e );
            }

        }
    }
    private static void clearReportFiles() {
        //clear all the report txt before
        try (BufferedWriter writer = new BufferedWriter( new FileWriter( "Report.txt" ) )) {
            //clear
            System.out.println("Haha, the previous report file is cleaned! Start new one!");
        } catch (IOException e) {
            System.out.println("Error clearing Report.txt: " + e.getMessage());
        }
        try (BufferedWriter writer = new BufferedWriter( new FileWriter( "ReportMax.txt" ) )) {
            //clear
            System.out.println("Haha, the previous report file is cleaned! Start new one!");
        } catch (IOException e) {
            System.out.println("Error clearing Report.txt: " + e.getMessage());
        }


    }

    private static void processFile(String perFile) throws Exception {
//        String perCompanyName = null;
//        int[] prices = null;
//
//        String[] perPricesStrs = null;
//        String perPricesLineOfCompanyStr = null;
//        String perPrices = null;
//        int colonJ = -1;
//        Company company1 = null;
//        boolean valueTypeRight = false;


        File file = new File( perFile );
        Scanner scanner = new Scanner( file );
        ArrayList<Company> companyList = new ArrayList<>();
        int minPrice = Integer.MAX_VALUE;
        int maxPrice = Integer.MIN_VALUE;
        boolean maxValid = false;
        boolean minValid = false;
        boolean companyNumberValid = false;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.startsWith( "Max:" )) {
                //Max:1000
                String maxValueType = line.split( ":" )[0];
                maxPrice = Integer.parseInt( line.split( ":" )[1] );

                int checkMax = Validator.checkValueFormat( line, maxValueType  );
                if (checkMax == maxPrice) {
                    maxValid = true;
                }
            } else if (line.startsWith( "Min:" )) {
                //Min:100
                String minValueType = line.split( ":" )[0];
                minPrice = Integer.parseInt( line.split( ":" )[1] );
                int checkMin = Validator.checkValueFormat( line, minValueType  );
                if (checkMin == minPrice) {
                    minValid = true;
                }
            } else if (line.startsWith( "CompanyNumber:" )) {
                //CompanyNumber:2
                String companyNumberType = line.split( ":" )[0];
                int companyNumber = Integer.parseInt( line.split( ":" )[1] );
                int checkCompanyNumber = Validator.checkValueFormat( line, companyNumberType  );
                if (checkCompanyNumber == companyNumber) {
                    companyNumberValid = true;
                }

            } else if (line.contains( ":" )) {
                //GameStart:200,300,120,300
                String companyName = line.split( ":" )[0];
                String[] companyPricesStr = (line.split( ":" )[1]).split( "," );
                //System.out.println ("aaaaaaa" + companyPricesStr);
                int[] companyPrices = new int[companyPricesStr.length];
                for (int i = 0; i < companyPricesStr.length; i++) {
                    int price = Integer.parseInt( companyPricesStr[i].trim() );
                    companyPrices[i] = price;
                }


                if (maxValid && minValid && companyNumberValid) {
                    companyList.add( new Company( companyName, companyPrices ) );
                }


            }
        }
        scanner.close();
        if (!companyList.isEmpty()) {
            Report report = new Report( minPrice, maxPrice, companyList );
            report.generateReport();
            report.generateReportMax();
        } else {
            System.out.println( "There is no valid report now!" );
        }


//        //use reader one by one in the args list
//        try (BufferedReader bfr3 = new BufferedReader ( new FileReader ( perFile ) )) {
//            String line;
//            ArrayList<String> lines = new ArrayList<> ();
//
//            boolean canRead = false;
//            while ((line = bfr3.readLine ()) != null) {
//                lines.add ( line );
//                canRead = true;
//                System.out.println ( "line :" + (lines.size () - 1) + "     " + line );
//
//
//
//
//
//
//                    //4. verify it exists
//            if (canRead) {
//
//               }
//
//
//
//                //lines[0] Max:1000
//                int colon0 = lines.get ( 0 ).indexOf ( ":" );
//                String checkMax = lines.get ( 0 ).substring ( 0, colon0 );
////                        System.out.println ( "String checkType0 ;" + checkMax );
//                int max = Integer.parseInt ( lines.get ( 0 ).substring ( colon0 + 1, lines.get ( 0 ).length () ) );
//
//                //lines[1] Min:100
//                int colon1 = lines.get ( 1 ).indexOf ( ":" );
//                String checkMin = lines.get ( 1 ).substring ( 0, colon1 );
//                int min = Integer.parseInt ( lines.get ( 1 ).substring ( colon1 + 1, lines.get ( 1 ).length () ) );
//                //lines[2] CompanyNumber:2
//                int colon2 = lines.get ( 2 ).indexOf ( ":" );
//
//                String checkCompanyName = lines.get ( 2 ).substring ( 0, colon2 );
//
//                int companyNumber = Integer.parseInt ( lines.get ( 2 ).substring ( colon2 + 1,
//                        lines.get ( 2 ).length () ) );
//                //use the company number to create a loop
//
////                        System.out.println ( "String checkType0 ;" + checkMax );
////                        System.out.println ( "int value0 " + max );
////
////                        System.out.println ( "String checkType1" + checkMin );
////                        System.out.println ( "int value1" + min );
////
////                        System.out.println ( "String checkCompanyNumber ;" + checkCompanyName );
////
////
////                        System.out.println ( "int companyNumber" + companyNumber );
//
//                //1. valueType check the int , if the type is right, then the int should be matched
//                int checkMaxV = Validator.checkValueFormat ( lines.get ( 0 ), checkMax );
//                int checkMinV = Validator.checkValueFormat ( lines.get ( 1 ), checkMin );
//                int checkCompanyNumberV = Validator.checkValueFormat ( lines.get ( 2 ), checkCompanyName );
//
//                //2. check the price >= 0 or not! if true, will return the same value in file
//                //so it should check every company's price , not the max min or number
//                //because the min and max is not always right!!!
//                //I think here need a loop and I can make those prices in an ArrayList
//                //the companyNumber is 2, so we have get(3) and get(4), starts from 3, to 3+number
//                //companyNumber :value2
//
//                if (checkMaxV != max || checkMinV != min || checkCompanyNumberV != companyNumber) {
//                    throw new WrongFormatException ( "The Value Type is Wrong, it should be Max, Min or " +
//                            "CompanyNumber!" );
//
//                } else {
//                    System.out.println ( "Congratulation! Your value type is correct!" );
//                    valueTypeRight = true;
//
//                }
//
//                //make a hashset to prevent multiple repitive check
//                HashSet<String> processedCompanies = new HashSet<> ();
//
//
//                //int j = 3; j < 3 + companyNumber; j++
//                for (int i = 3; i < lines.size (); i++) { //从公司开始的行数
//
//                    perPricesLineOfCompanyStr = lines.get ( i ); // C4:1,1,1,1
//                    System.out.println ( "perPricesLineOfCompany     " + perPricesLineOfCompanyStr );
//                    // eg: GameStart:200,300,120,300
//                    colonJ = perPricesLineOfCompanyStr.indexOf ( ":" );
//
//                    //String[] companyAfter3rdLine = new String[companyNumber];
//                    perCompanyName = perPricesLineOfCompanyStr.substring ( 0, colonJ );
//                    //GameStart
//                    ArrayList<String> allCompanyName = new ArrayList<> ();
//                    allCompanyName.add ( perCompanyName );
//
//                    if (!processedCompanies.contains ( perCompanyName )) {
//                        processedCompanies.add ( perCompanyName );
//
//                    } else {
//                        continue;
//                    }
//                    System.out.println ( "perCompanyName    1  " + perCompanyName );
//                    System.out.println(" allCompanyName      3" +  allCompanyName);
//
//                    // 200,300,120,300
//                    perPrices = perPricesLineOfCompanyStr.substring ( colonJ + 1,
//                            perPricesLineOfCompanyStr.length () );
//                    // [200,300,120,300]
//                    perPricesStrs = perPrices.split ( "," );
//
//                    //the int must be the [] not arraylist because the company constructor
//                    prices = new int[perPricesStrs.length];
//                    boolean priceRight = true;
//
//                    for (int k = 0; k < perPricesStrs.length; k++) {
//                        //[200,300,120,300]
//                        prices[k] = Integer.parseInt ( perPricesStrs[k].trim () );
////
////                                System.out.println ( "prices[k] " + prices[k] );
////                                System.out.println ( Arrays.toString ( prices ) );
//
//                        int checkPrice = Validator.checkPrice ( prices[k] );
//
//                        if (checkPrice != prices[k]) {
//                            System.out.println ( "The price in every company list is valid!" );
//                            priceRight = false;
//                            break;
//
//
//                        }
//
//                    }
//                    if (priceRight) {
//                        company1 = new Company ( perCompanyName, prices );
//                        companyList.add ( company1 );
//
////                            for (String s : allCompanyName) { //一个一个公司loop
////
////                                company1 = new Company ( s, prices );
////                                companyList.add ( company1 );
////
////                                Report report = new Report ( checkMinV, checkMaxV, companyList);
////                                report.generateReport ();
////                                report.generateReportMax ();
////
////                            }
//
//                    } else {
//                        System.out.println ( "Please make sure the valueType and prices are valid!" );
//                    }
//
//                }
//
//                if (!companyList.isEmpty ()) {
//                    Report report = new Report ( checkMinV, checkMaxV, companyList );
//                    report.generateReport ();
//                    report.generateReportMax ();
//                } else {
//                    System.out.println ( "There is no valid report now!" );
//                }
//
//                System.out.println ( "perCompanyName    1  " + perCompanyName );
//                System.out.println ( "Company company = new Company ( perCompanyName, prices);  2  " + company1 );
//                System.out.println ( "checkCompanyList    ;" + companyList );
//
//
//                //2: javac DataSystem.java
//                //3: java DataSystem input0.txt input1.txt input2.txt
//
//            }
//
//
//        }

    }


}
