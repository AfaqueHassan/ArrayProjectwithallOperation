
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrproject01;

/**
 *
 * @author Nadeem
 */
import java.util.Arrays;
import java.util.Scanner;
public class ArrProject01 {

    public static void main(String[] args) {
      
         try (Scanner sc = new Scanner(System.in)) {
            int[] DATA = {10, 20, 30, 40, 50, 60, 70}; // Initial array
            int choice;
            
            do {
                // Menu
                System.out.println("\n===== Data Structure Project Menu =====");
                System.out.println("1. Linear Search (Strings)");
                System.out.println("2. Binary Search (Integers)");
                System.out.println("3. Insert Element");
                System.out.println("4. Delete Element");
                System.out.println("5. Bubble Sort");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                
                switch (choice) {
                    case 1 -> {
                        sc.nextLine(); // clear buffer
                        String[] names = {"Ali", "Sara", "Ahmed", "Fatima", "Bilal"};
                        System.out.print("Enter name to search: ");
                        String ITEM = sc.nextLine().trim(); // take full name
                        boolean found = false;
                        for (int i = 0; i < names.length; i++) {
                            if (names[i].equalsIgnoreCase(ITEM)) {
                                System.out.println("Value found at Location: " + i);
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("Value not found!");
                    }
                    case 2 -> {
                        Arrays.sort(DATA); // keep array sorted before searching
                        System.out.println("Sorted Array: " + Arrays.toString(DATA));
                        System.out.print("Enter number to search: ");
                        int item = sc.nextInt();
                        int beg = 0, end = DATA.length - 1, mid, loc = -1, comparisons = 0;
                        while (beg <= end) {
                            mid = (beg + end) / 2;
                            comparisons++;
                            if (DATA[mid] == item) {
                                loc = mid;
                                break;
                            } else if (item < DATA[mid]) {
                                end = mid - 1;
                            } else {
                                beg = mid + 1;
                            }
                        }
                        if (loc != -1)
                            System.out.println("Value found at Location: " + loc);
                        else
                            System.out.println("Value not found!");
                        System.out.println("Comparisons made: " + comparisons);
                    }
                    case 3 -> {
                        System.out.println("Current Array: " + Arrays.toString(DATA));
                        System.out.print("Enter item to insert: ");
                        int insertItem = sc.nextInt();
                        System.out.print("Enter position (0 - " + DATA.length + "): ");
                        int pos = sc.nextInt();
                        
                        if (pos < 0 || pos > DATA.length) {
                            System.out.println("Invalid position!");
                            break;
                        }
                        
                        int[] newDATA = new int[DATA.length + 1];
                    System.arraycopy(DATA, 0, newDATA, 0, pos);
                        newDATA[pos] = insertItem;
                    System.arraycopy(DATA, pos, newDATA, pos + 1, DATA.length - pos);
                        DATA = newDATA;
                        System.out.println("Array after insertion: " + Arrays.toString(DATA));
                    }
                    case 4 -> {
                        System.out.println("Current Array: " + Arrays.toString(DATA));
                        System.out.print("Enter position to delete (0 - " + (DATA.length - 1) + "): ");
                        int delPos = sc.nextInt();
                        
                        if (delPos < 0 || delPos >= DATA.length) {
                            System.out.println("Invalid position!");
                            break;
                        }
                        
                        int[] delDATA = new int[DATA.length - 1];
                    System.arraycopy(DATA, 0, delDATA, 0, delPos);
                        for (int i = delPos + 1; i < DATA.length; i++) delDATA[i - 1] = DATA[i];
                        DATA = delDATA;
                        System.out.println("Array after deletion: " + Arrays.toString(DATA));
                    }
                    case 5 -> {
                        System.out.println("Current Array: " + Arrays.toString(DATA));
                        int[] sortDATA = Arrays.copyOf(DATA, DATA.length);
                        
                        for (int k = 0; k < sortDATA.length - 1; k++) {
                            boolean swapped = false;
                            for (int j = 0; j < sortDATA.length - k - 1; j++) {
                                if (sortDATA[j] > sortDATA[j + 1]) {
                                    int temp = sortDATA[j];
                                    sortDATA[j] = sortDATA[j + 1];
                                    sortDATA[j + 1] = temp;
                                    swapped = true;
                                }
                            }
                            System.out.println("After pass " + (k + 1) + ": " + Arrays.toString(sortDATA));
                            if (!swapped) break; // stop early if sorted
                        }
                    }
                    case 6 -> System.out.println("Exiting program...");
                        
                    default -> System.out.println("Invalid choice! Try again.");
                }
                // 1. Linear Search on Strings
                // 2. Binary Search on Integers
                // 3. Insert Element
                // 4. Delete Element
                // 5. Bubble Sort
                // 6. Exit
                                
            } while (choice != 6);
        } // Initial array
    }
}
