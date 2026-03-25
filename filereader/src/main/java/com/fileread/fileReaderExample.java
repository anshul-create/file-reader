package com.fileread;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class fileReaderExample {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);
            String filePath = sc.nextLine();
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                count++;
                System.out.println(line);
            }
            System.out.println(count);
            br.close();

        } catch (IOException e) {
            System.err.println("Error reading files" + e.getMessage());
        }
    }
}