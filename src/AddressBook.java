import java.util.ArrayList;

public class AddressBook {
    private ArrayList<DirectoryEntry> theDirectory;

    public AddressBook() {
        theDirectory = new ArrayList<>();
    }

    public int findEntryIndex(String name) {
        for (int i = 0; i < theDirectory.size(); i++) {
            if (theDirectory.get(i).getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public void addEntry(DirectoryEntry directoryEntry) {
        if (directoryEntry.getName().isEmpty()) {
            System.out.println("Invalid name, entry could not be added.");
            return;
        }
        
        if (directoryEntry.getNumber().isEmpty()) {
            System.out.println("Invalid number, entry could not be added.");
            return;
        }
        
        theDirectory.add(directoryEntry);
        System.out.println("\"" + directoryEntry.getName() + "\"" + " has been added.");
    }

    public void removeEntry(String name) {
        if (findEntryIndex(name) == -1) {
            System.out.println("Could not find " + "\"" + name + "\"" + ", no entry was removed.");
            return;
        }

        theDirectory.remove(findEntryIndex(name));
        System.out.println("\"" + name + "\"" + " has been removed.");
    }

    public void updateEntry(String oldName, String newName, String number) {
        if (findEntryIndex(oldName) == -1) {
            System.out.println("\"" + oldName + "\"" + " does not exists.");
            return;
        }

        if (!number.isEmpty()) {
            try {
                theDirectory.get(findEntryIndex(oldName)).setNumber(number);
                System.out.println("\"" + oldName + "\"" + "'s number was updated.");
            }
            catch (IllegalArgumentException e) {
                System.out.println("Invalid number, \"" + oldName + "\"" + "'s number was not updated.");
            }
        }

        if (!newName.isEmpty()) {
            try {
                theDirectory.get(findEntryIndex(oldName)).setName(newName);
                System.out.println("\"" + oldName + "\"" + "'s name was updated.");
            }
            catch (IllegalArgumentException e) {
                System.out.println("Invalid name, \"" + oldName + "\"" + "'s name was not updated.");
            }
        }
    }

    public void listEntries() {
        if (theDirectory.isEmpty()) {
            System.out.println("No entries available.");
            return;
        }

        System.out.println("\nEntries:");

        for (DirectoryEntry directoryEntry : theDirectory) {
            System.out.println(directoryEntry);
            System.out.println();
        }

        System.out.println();
    }
}
