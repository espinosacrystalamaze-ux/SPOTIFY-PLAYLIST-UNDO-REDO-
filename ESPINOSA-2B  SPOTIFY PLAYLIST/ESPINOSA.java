/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espinosa;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
/**
 *
 * @author BED
 */
public class ESPINOSA {


    public static void main(String[] args) {
        ArrayList<String> playlist = new ArrayList<>();
        Stack<ArrayList<String>> undoStack = new Stack<>();
        Stack<ArrayList<String>> redoStack = new Stack<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: // Add song
                    undoStack.push(new ArrayList<>(playlist)); // Save current state
                    redoStack.clear(); // Clear redo history
                    System.out.print("Enter song title: ");
                    String song = scanner.nextLine();
                    playlist.add(song);
                    System.out.println("Song added: " + song);
                    break;

                case 2: // Remove last song
                    if (!playlist.isEmpty()) {
                        undoStack.push(new ArrayList<>(playlist)); // Save current state
                        redoStack.clear();
                        String removed = playlist.remove(playlist.size() - 1);
                        System.out.println("Removed song: " + removed);
                    } else {
                        System.out.println("Playlist is empty. Nothing to remove.");
                    }
                    break;

                case 3: // Undo
                    if (!undoStack.isEmpty()) {
                        redoStack.push(new ArrayList<>(playlist)); // Save current state to redo
                        playlist = undoStack.pop(); // Restore previous state
                        System.out.println("Undo successful.");
                    } else {
                        System.out.println("Nothing to undo.");
                    }
                    break;

                case 4: // Redo
                    if (!redoStack.isEmpty()) {
                        undoStack.push(new ArrayList<>(playlist)); // Save current state to undo
                        playlist = redoStack.pop(); // Restore redo state
                        System.out.println("Redo successful.");
                    } else {
                        System.out.println("Nothing to redo.");
                    }
                    break;

                case 5: // View playlist
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty.");
                    } else {
                        System.out.println("Current Playlist:");
                        for (int i = 0; i < playlist.size(); i++) {
                            System.out.println((i + 1) + ". " + playlist.get(i));
                        }
                    }
                    break;

                case 6: // Exit
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

    
    

