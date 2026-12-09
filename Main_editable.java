// This is algorithm before vibecoding frontend! - Marcus & Coby
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static int linearSearch(ArrayList<Integer> arr, int target) {
        for (int i = 0; i < arr.size(); i++) { //searches through the array for the target value, returns index if found, -1 if not found.
            if (arr.get(i) == target) {
                return i;
            }
        }
        return -1;
    }

    public static String binarySearch(ArrayList<Integer> sortedArr, int target) { // requires a sorted array (bubble sort)
        int left = 0; //lower bound
        int right = sortedArr.size() - 1; //upper bound
        while (left <= right) { 
            int mid = left + (right - left) / 2; // finds the middle index of the array
            if (sortedArr.get(mid) == target) { // if the middle index is equal to the target, return the index.
                return "" + target + " found in " + mid; // returns the index of target value.
            }
            if (sortedArr.get(mid) < target) { // if the value in the middle index is less than the target, search the right half of the array.
                left = mid + 1; // increase lower bound to mid + 1, since the target must be in the right half of the array.
            } else {
                right = mid - 1; // if the value in the middle index is greater than the target value, search the left half of the array.
            }
        }
        return "Target not found!"; // null target value.
    }

    public static void selectionSort(ArrayList<Integer> arr) { //O(n^2) time complexity, bc of nested loops.
        for (int i = 0; i < arr.size() - 1; i++) { //loops from start to end of the array.
            int minIndex = i; // assumes the first index is the minimum value.
            for (int j = i + 1; j < arr.size(); j++) { // loops through the rest of the array to find the minimum value.
                if (arr.get(j) < arr.get(minIndex)) { // if the value at index j is less than the value at minIndex, update minIndex to j.
                    minIndex = j;
                }
            }
            int temp = arr.get(minIndex); // temporary placeholder for the value to be replaced by the following minimum.
            arr.set(minIndex, arr.get(i)); // replaces the value at minIndex with the value at index i.
            arr.set(i, temp); // the last minimum index becomes the value at index i.
        }
    }

    public static void bubbleSort(ArrayList<Integer> arr) {
        for (int i = 0; i < arr.size() - 1; i++) {
            for (int j = 0; j < arr.size() - i - 1; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j + 1));
                    arr.set(j + 1, temp);
                }
            }
        }
    }












    public static ArrayList<Integer> createArray() {
        /* 
            - Problem Specification wants us to create a dynamic array that can be resized 
            and can take user input until the user wants to stop,
            which matches what we want to do.
        */
        ArrayList<Integer> usersArrList = new ArrayList<Integer>();
        int count = 0; 
        boolean stop = false;
        while (!stop) { // inputting array until user wants to stop.
            boolean usedYesOrNo = false;
            Scanner scanner = new Scanner(System.in);
            System.out.println("Input your " + (count + 1) + "th value:");
            int input = scanner.nextInt();
            usersArrList.add(input);
            System.out.println(usersArrList);

            while (!usedYesOrNo) {
                System.out.println("Do you want to continue? (y/n)");
                char answer = scanner.next().charAt(0);
                if (answer == 'n') {
                    stop = true;
                    usedYesOrNo = true;
                }
                else if (answer == 'y') {
                count++;
                usedYesOrNo = true;
                }
                else {
                    System.out.println("Invalid input, please enter 'y' or 'n'");
                }
            }
        }
        System.out.println("Your final array is: " + usersArrList);
        return usersArrList;

    }
    public static void main(String[] args) {
        File file = new File("mainBeforeVibeCode.txt");
        file.setReadOnly();
        
        // Call createArray() to store the returned array in main.
        ArrayList<Integer> usersArrList = createArray();

        // Scanner input method
        Scanner scanner = new Scanner(System.in);
        //  whether the user wants to use linear search or binary search:
        System.out.println("Do you want to use linear search or binary search? (l/b)");
        char searchType = scanner.next().charAt(0);
        if (searchType == 'l') {
            System.out.println("input target value: ");
            int target = scanner.nextInt();
                if (linearSearch(usersArrList, target) == -1) {
                    System.out.println("Target not found!");
                }
                else {
                    System.out.println("Target found in: " + linearSearch(usersArrList, target));
                }
        }
        else if (searchType == 'b') {
            // MUST sort array first before binary search, therefore prompt user to choose between sorts.
            System.out.println("Do you want to use, selection sort or bubble sort? (s/b)");
            char sortType = scanner.next().charAt(0);
            if (sortType == 's') {
                selectionSort(usersArrList);
            }
            else if (sortType == 'b') {
                bubbleSort(usersArrList);
            }
            else System.out.println("Invalid input, please enter 's' or 'b' next time.");

            //commence binary search.
            System.out.println("Your sorted array is: " + usersArrList);
            System.out.println("input target value: ");
            int target = scanner.nextInt();
            System.out.println(binarySearch(usersArrList, target));
        }

    }
}
