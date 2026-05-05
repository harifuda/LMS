package com.foobar.comsc76.dsa;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Library {
    public static Map<Integer, Book> bookMap = new TreeMap<>();
    public static void main(String[] args) {
        Scanner stdin = new Scanner(System.in);
        System.out.print("Please specify the datafile: ");
        String fileName = stdin.nextLine();

        while(!checkFileExists(fileName)) {
            System.out.println("The path " + fileName + " either does not exist or is inaccessible.");
            System.out.print("Please re-specify the datafile: ");
            fileName = stdin.nextLine();
        }
        File bookFile = new File(fileName);
        loadToMap(bookFile);

        System.out.println("Welcome to the Lavoisier Library Management System, please choose an option: ");

        StringBuilder builder = new StringBuilder();
        builder.append("1: List all books in the system\n");
        builder.append("2: Add a book\n");
        builder.append("3: Borrow a book\n");
        builder.append("4: Return a book\n");
        builder.append("5: Remove a book\n");
        builder.append("6: Search for a book\n");

        System.out.println(builder);

        System.out.println();
        String input = stdin.nextLine();
        while (!input.isEmpty()) {
            switch(input.charAt(0)) {
                case '1':
                    bookMap.forEach((k,v) -> System.out.println(k+ "|" + v));
                    break;
                case '2':
                   // TODO: Ask user for book info
                    break;
                case '3':
//                    System.out.printf("Make your choice [1-%d]\n", bookMap.size());
//                    int key = stdin.nextInt();
//                    System.out.println(bookMap.get(key));
                    // TODO: Ask for book info & update status
                    break;
                case '4':
                    // TODO: Revert status back
                    break;
                case '5':
                    // TODO: Ask user for
                    break;
                case '6':
                    break;
                default:
                    System.out.println("Unknown option, please enter a number from 1 to 6");
            }
            System.out.println(builder);
            input = stdin.nextLine();
        }
    }

    private static boolean checkFileExists(String path) {
        try (Scanner ignored = new Scanner(new File(path))) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void addBook(Map<Integer, Book> map, Book book) {
        //map
    }

    private static void loadToMap(File file) {
        try (Scanner fileReader = new Scanner(file)) {
            int bookId = 1;
            while (fileReader.hasNext()) {
                //System.out.println(fileReader.nextLine());
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] pointer = line.split("\\s*,\\s*");
                if (pointer.length >= 4) {
                    // Title, year, and isbn remain unchanged
                    String title = pointer[0];
                    String year = pointer[pointer.length - 1];
                    String isbn = pointer[pointer.length - 2];
                    // Authors' names range from 1 to 4
                    StringBuilder builder = new StringBuilder();
                    for (int x = 1; x < pointer.length - 2; x++) {
                        if (!builder.isEmpty())
                            builder.append(", ");

                        //String pointerString = pointer[x];
                        //System.out.print(pointerString);
                        builder.append(pointer[x]);
                        //System.out.println(authorArray[x]);
                    }
                    String author = builder.toString();
                    bookMap.put(bookId++, new Book(title, author, isbn, year));

                } else {
                    System.out.printf("Skipping line #%d, bad format.\n", bookId);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void listBooks(File bookFile) {
        try (Scanner reader = new Scanner(bookFile)) {
            while(reader.hasNext()) {
                System.out.println(reader);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }
}