import java.util.*;
import java.io.*;
import java.nio.*;
import java.nio.charset.*;
import java.nio.file.Path;

class Contact implements Comparable<Contact>{
    String name;
    String phone;
    boolean fav;

    Contact(String name, String phone, boolean fav) {
        this.name = name;
        this.phone = phone;
        this.fav = fav;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public int compareTo(Contact c) {
        int nameComp = this.name.compareToIgnoreCase(c.name);
        if(nameComp != 0) return nameComp;
        return this.phone.compareTo(c.phone);
        
    }
}


public class PBook {
    static TreeSet<Contact> database = new TreeSet<>();
    public static void makeSpace() {
        for(int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    public static TreeSet<Contact> getData() {
        try {
            database.clear();   
            Scanner fileInput = new Scanner(
                Path.of("contacts.csv"),
                StandardCharsets.UTF_8
            );
            while(fileInput.hasNextLine()) {
                String[] data = fileInput.nextLine().split("\\|");
                database.add(new Contact(data[0], data[1], Boolean.parseBoolean(data[2])));
            }
            fileInput.close();
        } catch (Exception e) {
            System.out.println("(!)> Unable to read the Database!!!");
            
        }
        return database;
    }

    public static boolean writeData(Contact c) {
        return database.add(c);
        
    }

    public static void saveData() {
        try {
            PrintWriter out = new PrintWriter(
                "contacts.csv",
                StandardCharsets.UTF_8
            );

            for(Contact row  : database) {
                out.println(row.name + "|" + row.phone + "|" + row.fav);
            }
            out.close();
        } catch (Exception e) {
            System.out.println("(!)> Unable to access Database!!");
        }
    }

    public static void formateData(TreeSet<Contact> ts) {
        int mx = 0;
        for(Contact c : ts) {
            if(c.name.length() > mx) mx = c.name.length();
        }
        System.out.println("NAMES" + " ".repeat(Math.abs(mx - 5)) + " | " + "PHONE NO." + " ".repeat(6) + " | "  + "FAV"); 
        for(Contact c : ts) {
            System.out.println(c.name + " ".repeat(mx - c.name.length()) + " | " + c.phone + " ".repeat(5) + " | " + ((c.fav) ? "*" : " "));
        }
    }

    public static TreeSet<Contact> findBy(String name, int opt) {
        TreeSet<Contact> nameDatabase = new TreeSet<>();
        if(database.size() == 0) database = PBook.getData();
        for(Contact c : database) {
            if(opt == 1 && c.name.startsWith(name)) nameDatabase.add(c);
            else if(opt == 2 && c.phone.startsWith(name)) nameDatabase.add(c);
        }
        return nameDatabase;
    }

    public static void help() {
        String helpMsg = "Commands\n!cls: To clear the screen.\n!add : To add a new Contact.\n!list : To view all contacts.\n!find : To find a contact.\n!del : To delete a contact.\n!clear : To Empty the list.";
        System.out.println(helpMsg);
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        PBook.help();
        while(true) {
            
            System.out.print(">> ");
            String command = in.nextLine();

            //Help
            if(command.equals("!help")) {
                PBook.help();
            }
            //Clear
            else if(command.equals("!cls")) {
                for(int i = 0; i < 100; i++) System.out.println();
            }
            //Exiting
            else if(command.equals("!exit")) {
                 break;
            }

            //Adding Contact
            else if(command.equals("!add")) {
                System.out.println();
                System.out.print(" > Name: ");
                String name = in.nextLine().strip();
                if(name.length() == 0) {
                    System.out.println("(!)> Something Went Wrong !!");
                    continue;
                }
                System.out.print(" > Phone: ");
                String phone = in.nextLine().strip();
                if(phone.length() == 0 || phone.length() != 10) {
                    System.out.println("(!)> Something Went Wrong !!");
                    continue;
                }  
                boolean valid = true;
                for(char i : phone.toCharArray()) {
                    if(!Character.isDigit(i)) {
                        
                        valid = false;
                        break;
                    }
                }
                if(!valid) {
                    System.out.println("(!)> Something Went Wrong !!");
                    continue;
                }
                
                
                System.out.print(" > Add Fav : ");
                String isFav = in.nextLine().strip();
                boolean fav = false;
                if(isFav.equalsIgnoreCase("Y")) fav = true;
                boolean fine = PBook.writeData(new Contact(name, phone, fav));
                if(fine) {
                    PBook.saveData();
                    System.out.println("> Added !!");
                } else {
                    System.out.println("(!)> duplicate Record!!");
                    continue;
                }
            }

            //Display the list
            else if(command.equals("!list")) {
                database = PBook.getData();
                PBook.formateData(database);
                System.out.println("Total: " + database.size());
            }

            //Find
            else if(command.equals("!find")) {
                System.out.print("(1) : Find by Name, (2) : Find by PhoneNo : ");
                int opt = Integer.parseInt(in.next());
                
                in.nextLine();
                if(opt == 1) {
                    System.out.print(" > Enter Name: ");
                    String name = in.nextLine();
                    PBook.formateData(PBook.findBy(name, 1));
                } else if(opt == 2) {
                    System.out.print(" > Enter PH: ");
                    String ph = in.nextLine();
                    PBook.formateData(PBook.findBy(ph, 2));
                } else {
                    System.out.print("(!)> Error! ");
                }
                System.out.println();
            }

            //delete
            else if(command.equals("!del")) {
                System.out.print(" > Enter Full Name : ");
                String targetName = in.nextLine();
                if(database.size() == 0) database = PBook.getData();
                boolean find = false;
                Contact target = null;
                for(Contact i : database) {
                    if(i.name.equals(targetName)) {
                        find = true;
                        target = i;
                        break;
                    }
                }
                if(!find) {
                    System.out.println(" (!)> Invalid Name !");
                    continue;
                } else {
                    System.out.print("Do you Want to delete " + targetName + ": ");
                    String ask = in.next();
                    in.nextLine();
                    if(ask.equalsIgnoreCase("y")) {
                        database.remove(target);
                        System.out.print(" > Deleted Record : ");
                        System.out.println(target.name + " | " + target.phone + " | " + target.fav);
                        PBook.saveData();
                    }
                }
            }
            
            //clear
            else if(command.equals("!clear")) {
                System.out.print("> Are you sure: ");
                String sure = in.next();
                in.nextLine();
                if(sure.equalsIgnoreCase("y")) {
                    database.clear();
                    PBook.saveData();
                    System.out.println("> All Data Cleared!!!");
                }
            }
        }
        in.close();
    }
}
