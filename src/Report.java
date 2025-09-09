import java.io.*;
import java.util.ArrayList;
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

public class Report extends Object {
    //This class records data associated with the generated reports.
    //Fields
    private int minPrice; //The minimum price used in generating the report
    private int maxPrice; //maximum price

    private ArrayList<Company> companyList; //A list of all the companies to be processed.

    //Constructors:
    public Report(int minPrice, int maxPrice, ArrayList<Company> companyList) {
        //Construct a newly allocated Report object and instantiate the fields to the specified parameters.
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.companyList = companyList;
    }
    //Methods:
    public int getMinPrice() {
        return minPrice;
    }

    public int getMaxPrice() {
        return maxPrice;
    }
    public ArrayList<Company> getCompanyList() {
        return companyList;
    }
    public void generateReport() {
        //Generates an output file named "Report.txt" using the format described
        File reportFile = new File( "Report.txt" );
        try (BufferedWriter bfr1 = new BufferedWriter( new FileWriter( reportFile) )) {

            //String report = null;
            ArrayList<String> report = new ArrayList<>();
            // in the next section: Report.txt format:

            //2. All prices are within the range. // If all prices are between the min and max.
            //3. [Company Name] Report
            //4. [Above Maximum/Below Minimum] at [position] with [price].
            // 5. Repeat for every applicable position.

            for (Company company : companyList) {
                // 1. [Company Name] Report
                bfr1.write( company.getName() + " Report\n" );
                boolean allInRange = true;
                int[] prices = company.getPrices();
                for (int i = 0; i < prices.length; i++) {
                    if (prices[i] < this.minPrice) {
                        String below = String.format( "Below Minimum Price at %d with %d.\n", i, prices[i] );
                        allInRange = false;
                        bfr1.write( below );
                    } else if (prices[i] > this.maxPrice) {
                        String above = String.format( "Above Maximum Price at %d with %d.\n", i, prices[i]);
                        allInRange = false;
                        bfr1.write( above );
                    }
                }
                if (allInRange) {
                    String betweenMinAndMax = "All prices are within the range.\n";
                    bfr1.write( betweenMinAndMax );

                }

//                Company perCompanyInArrayList = company; //1. use the loop to get per company
//
//                String perCompany = String.format ( "%s Report\n", company );
//                report.add ( perCompany );
//
//                System.out.println ( "perCompanyInArrayList = companyList.get ( i );" + company );
////            ArrayList<Company> perCompanyInArrayList = this.getCompanyList();
//
//                //2. then check the int[] of every company's price
//                int[] perCompanyPriceList = perCompanyInArrayList.getPrices ();
//                //it would be many price in the list, so use another loop to check one by one
//                //3. and see if all the price in between the min and max
//                for (int j = 0; j < perCompanyPriceList.length; j++) {
//                    //for the list, use[i], for arrayList,use get(i)
//                    int perPriceOfList = perCompanyPriceList[j];
//
//                    int minInPerCompanyReport = getMinPrice ( perCompanyPriceList ); //use getMAx logic and
//                    getMin to check every
//                    // company's
//                    // max min
//                    int maxInPerCompanyReport = getMaxPrice ( perCompanyPriceList );
//
//                    //if prices are NOT between the min and max.
//                    if (perPriceOfList > maxInPerCompanyReport) { //it needs a loop to update every price in the list
//                        //be like: RedBerry Report
//                        //[Above Maximum/Below Minimum] at [position] j with [price].
//                        String above = String.format ( "Above Maximum Price at %d with %d.\n", j, perPriceOfList );
//                        //report = above;
//                        report.add ( above );
//                        bfr1.write ( company + above );
//                        //check
//
//                        System.out.println ( "[Above Maximum] at [position] with [price]." + above );
//
//                        allValid = false;
//                    } else if (perPriceOfList < minInPerCompanyReport) {
//                        String below = String.format ( "Below Minimum Price at %d with %d.\n", j, perPriceOfList );
//                        //report = below;
//                        report.add ( below );
//                        bfr1.write ( company + below );
//                        System.out.println ( "[Below Minimum] at [position] with [price]." + below );
//                        allValid = false;
//
//                    }
//                    //要不要用StringBuilder来append？？？
//
//                    if (perPriceOfList >= minInPerCompanyReport && perPriceOfList <= maxInPerCompanyReport) {
//                        //If all prices are between the min and max.
//                        //it would just be once, not every time comparing the price
//                        //be like: GameStart Report
//                        //All prices are within the range.
//                        //so do not use the loop
//                        String betweenMinAndMax = String.format ( "%s Report\nAll prices are within the range.\n",
//                                perCompanyInArrayList );
//
//                        //report = betweenMinAndMax;
//                        report.add ( betweenMinAndMax );
//                        System.out.println ( "If all prices are between the min and max." + betweenMinAndMax );
//                        bfr1.write ( company + betweenMinAndMax );
//                    }
//
//
//                }


            }
//            //i and j
//            if (report != null) {
//                bfr1.write ( String.valueOf ( report ) );
//            } else {
//                System.out.println ("OMG, report is null!");
//            }
//            //in the end of the try, should use close (here don't use flush)
//            bfr1.close ();




        } catch (NumberFormatException e) {
            e.printStackTrace();

        } catch (IOException e) {
            throw new RuntimeException( e );
        }

    }
    public void generateReportMax() {
        //Generates an output file named "ReportMax.txt" using the format
        File reportMaxFile = new File( "ReportMax.txt" );
        try (BufferedWriter bfr2 = new BufferedWriter( new FileWriter( reportMaxFile) )) {

            //1. it should be a loop, by order companies appear in the log file
            for (Company company : companyList) {
                int maxPrice2 = Integer.MIN_VALUE;
                for (int price : company.getPrices()) {
                    if (price > maxPrice2) {
                        maxPrice2 = price;
                    }
                }
                //GameStart-300
                String maxReport = String.format("%s-%d\n" , company.getName(), maxPrice2 );
                bfr2.write( maxReport );

            }
            //The format of the report will include the company name and the associated maximum price.
            //[Company Name]-[MaxPrice]
            //[Company Name]-[MaxPrice]
            //Consider the following example, using the log file we introduced in the description:
            //GameStart-300
            //RedBerry-1000
            //Note: The Report Max file should list companies in the order they appear in the log file.

//
//
//            for (int i = 0; i < companyList.size (); i++) {
//                Company perCompanyInArrayListMax = companyList.get ( i );
//                int[] perCompanyPriceList = perCompanyInArrayListMax.getPrices ();
//
//                //we already have the logic inside the getMax and getMin
//                //So do not need another loop
//                int maxInPerCompanyReportMax = getMaxPrice (perCompanyPriceList);
//
//                System.out.println ("In ReportMax.txt, max price is   " + maxInPerCompanyReportMax);
//
//                String maxReport= String.format ("%s-%d" , i, maxInPerCompanyReportMax );
//
//
//                bfr2.write ( maxReport );
//
//            }
//
//            bfr2.close ();
        } catch (NumberFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException( e );
        }
    }
}
