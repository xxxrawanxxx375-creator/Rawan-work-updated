/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectgroupd;


import java.io.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author A
 */
public class FileManager {
    
    public static void saveCustomer(Costumer c) {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("costumers.txt",true));

            writer.println(
                    c.getName() + "," +
                    c.getPhone() + "," +
                    c.getCard().getCardId() + "," +
                    c.getCard().getCardHolder() + "," +
                    c.getCard().getCVV() + "," +
                    c.getCard().getExDate()
            );

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving customer : "+e.getMessage());

        }
    }

    public static ArrayList<Costumer> readCostumers() {

        ArrayList<Costumer> costumers = new ArrayList<>();

        try {

            File file = new File("costumers.txt");

            if (!file.exists()) { System.out.println("File not found.");
                return costumers;
            }

            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();

                String[] data = line.split(",");

                String name = data[0];
                String phone = data[1];

                Payment card = new Payment(
                        data[2],
                        data[3],
                        data[4],
                        data[5]
                );

                Costumer costumer =
                        new Costumer(name, phone, card);

                costumers.add(costumer);
            }

            input.close();

        } catch (Exception e) {

            System.out.println("Error reading costumers : "+e.getMessage());

        }

        return costumers;
    }
    
    
    
}
