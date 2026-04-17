package com.example.registration;

import java.io.*;
import java.util.Scanner;

public class FileManager {

    private static final String FILE = "users.txt";


    public static void saveUser(String username, String password, String email) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(username + "|" + password + "|" + email + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static boolean checkCredentials(String username, String password) {
        try (Scanner sc = new Scanner(new File(FILE))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split("\\|");
                if (parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {

        }
        return false;
    }


    public static boolean userExists(String username) {
        try (Scanner sc = new Scanner(new File(FILE))) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split("\\|");
                if (parts[0].equals(username)) return true;
            }
        } catch (FileNotFoundException e) {
            return false;
        }
        return false;
    }
}
