/*
 Code is for billing in restaurants
 
 
 used HashMap for storing Menu -> Menu Class
 used number of ArrayList to store the itemName,itemPrice,NumberofItemTaken,totalItemPrice
 store bill in bill.txt using FileWriter class
 printed bill in console to verify
 bill.txt is printed using java print Service API
 
 
 Author : Abhinay Reddy
 
*/

import java.util.*;
import java.io.*;
import javax.print.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();

        // for Admin Service
        // taken input from admin -> for Menu
        System.out.print("Enter the number of items in your Menu : ");
        int NumberofItems = sc.nextInt();
        menu.setNumberOfItems(NumberofItems);

        System.out.println("Enter the Item Names and Their Prices");
        String itemName = "";
        int price = 0;

        // for Menu

        for (int i = 0; i < NumberofItems; i++) {
            System.out.print("Enter the Item Name : ");
            itemName = sc.next();
            System.out.print("Enter the price of " + itemName + " : ");
            price = sc.nextInt();
            menu.insert(itemName, price);
        }

        menu.display();

        // for customer serivice

        List<String> itemsTaken = new ArrayList<>(); // to store the itemName
        List<Integer> itemPrice = new ArrayList<>(); // to store the cost of each item
        List<Integer> itemCount = new ArrayList<>(); // to store the number of each item taken by customer
        List<Integer> totalItemPrice = new ArrayList<>(); // total price of each item seperatley
        int totalCost = 0; // entire bill amount

        // enter the customer taken items

        System.out.print("Enter the number of items taken by customer : ");
        int taken = sc.nextInt();

        for (int i = 0; i < taken; i++) {
            System.out.print("Enter the Item Name :");
            itemName = sc.next();

            // handling the items -> whether they exit in menu or not
            if ((menu.get(itemName)) == -1) {
                System.out.println("entered item is not menu . please try enter the item correctly");
                i--;
                continue;
            }

            price = menu.get(itemName);
            System.out.print("Enter the number of " + itemName + " taken :");
            int countItem = sc.nextInt();

            int totalItemCost = price * countItem;

            // store the item details

            itemsTaken.add(itemName);
            itemPrice.add(price);
            itemCount.add(countItem);
            totalItemPrice.add(totalItemCost);

            totalCost += totalItemCost;
        }

        // printing the bill in console to verify

        System.out.println("-----------------------------Bill---------------------------------------");
        System.out.println("\tItem Name\tItem price\tNumber Of Items \t Total Item Cost");
        for (int i = 0; i < taken; i++) {
            System.out.println("\t" + itemsTaken.get(i) + "\t\t" + itemPrice.get(i) + "\t\t" + itemCount.get(i)
                    + "\t\t\t\t" + totalItemPrice.get(i));
        }
        System.out.println();
        System.out.println("Total Cost : " + totalCost);

        // saving bill to text file

        // first of trying to store in data in form in string using StringBuilder class
        // for effeciency
        StringBuilder bill = new StringBuilder();

        bill.append("-----------------------------Bill------------------------------------\n");
        bill.append("\tItem Name\tItem price\tNumber Of Items \t Total Item Cost\n");

        for (int i = 0; i < taken; i++) {
            bill.append("\t")
                    .append(itemsTaken.get(i)).append("\t\t")
                    .append(itemPrice.get(i)).append("\t\t\t\t")
                    .append(itemCount.get(i)).append("\t\t\t\t\t")
                    .append(totalItemPrice.get(i)).append("\n");
        }
        bill.append("\nTotal Cost : ").append(totalCost).append("\n");

        // creation of bill.txt file -> to save in your local System
        // Save bill string to file -> using java FileWriter Class

        // handling the Exception using try catch

        FileWriter fw = null;

        try {
            fw = new FileWriter("bill.txt");
        } catch (Exception e) {
            System.out.println("Failed to create a file");
            System.out.println("Reason : " + e.getMessage());
        }

        if (fw == null) {
            System.out.println("Unable to create file. Please check permissions or path.");
        } else {
            try {
                fw.write(bill.toString());
                fw.close(); // closing of fileWriter Object -> to free from resources
                System.out.println("Bill saved to bill.txt");
            } catch (Exception e) {
                System.out.println("Failed to write data in Bill.txt");
                System.out.println("Reason         : " + e.getMessage());
            }
        }

        // after the completion of saving the file in bill.txt
        // now file is alreadly available in System

        // Printing Bill.txt

        /*
         * 
         * from official doc of java :
         * https://docs.oracle.com/javase/8/docs/api/javax/print/package-summary.html
         * 
         * A typical application using the Java Print Service API performs these steps
         * to process a print request:
         * 
         * 1.Chooses a DocFlavor.
         * 2.Creates a set of attributes.
         * 3.Locates a print service that can handle the print request as specified by
         * the DocFlavor and the attribute set.
         * 4.Creates a Doc object encapsulating the DocFlavor and the actual print data,
         * which can take many forms including: a Postscript file, a JPEG image, a URL,
         * or plain text.
         * 5.Gets a print job, represented by DocPrintJob, from the print service.
         * 6.Calls the print method of the print job.
         * 
         */
        // here data is getting from used StringBuilder objet bill

        try {

            String billData = bill.toString();

            DocFlavor flavor = DocFlavor.STRING.TEXT_PLAIN;
            Doc doc = new SimpleDoc(billData, flavor, null);

            PrintService service = PrintServiceLookup.lookupDefaultPrintService();

            if (service == null) {
                System.out.println("No default printer found!");
                return;
            }

            DocPrintJob job = service.createPrintJob();
            job.print(doc, null);

            System.out.println("Bill sent to printer.");
        } catch (PrintException pe) {
            System.out.println("Printing failed: " + pe.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());

        }

        /*
         * 
         * //here in commented we are getting data from bill.txt
         * 
         * try
         * {
         * FileInputStream fis = new FileInputStream("bill.txt");
         * 
         * DocFlavor flavor = DocFlavor.INPUT_STREAM.AUTOSENSE;
         * Doc doc = new SimpleDoc(fis, flavor, null);
         * 
         * PrintService service = PrintServiceLookup.lookupDefaultPrintService();
         * 
         * if (service == null) {
         * System.out.println("No default printer found!");
         * return;
         * }
         * 
         * DocPrintJob job = service.createPrintJob();
         * job.print(doc, null);
         * 
         * fis.close();
         * System.out.println("Bill sent to printer.");
         * }
         * catch(Exception e)
         * {
         * e.printStackTrace();
         * }
         * 
         */
    }
}

// using the Menu Class to Store The Menu and Number of Items in Menu

class Menu {

    // for retrieving items price -> using HashMap : for getting data in O(1) time
    // {in single operation}
    Map<String, Integer> items;
    int Number_of_items;

    Menu() {
        this.items = new HashMap<>();
    }

    void setNumberOfItems(int ItemCount) {
        this.Number_of_items = ItemCount;
    }

    int getNumberOfItems() {
        return this.Number_of_items;
    }

    void insert(String item, int price) {
        items.put(item, price);
    }

    int get(String item) {
        if (!items.containsKey(item)) {
            return -1;
        }
        return items.get(item);
    }

    void display() {
        System.out.println("---------------MENU--------------------");
        System.out.println("\tItem Name\tItem price");
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            System.out.println("\t" + entry.getKey() + "\t\t" + entry.getValue());
        }
        System.out.println();
    }
}
