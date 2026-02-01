public class Main {
    static void main() {
        AddressBook addressBook = new AddressBook();

        addressBook.addEntry(new DirectoryEntry("Person A", "012-3456"));
        addressBook.addEntry(new DirectoryEntry("Person B", "000-0000"));
        addressBook.addEntry(new DirectoryEntry("Person C", "524 6346"));
        addressBook.addEntry(new DirectoryEntry("Person D", "1284931"));
        addressBook.addEntry(new DirectoryEntry("Person E", "864-1672"));
        addressBook.addEntry(new DirectoryEntry("Person F", "165-8301"));
        addressBook.addEntry(new DirectoryEntry("Person G", "940-1357"));
        addressBook.addEntry(new DirectoryEntry("Person H", "753-4564"));

        addressBook.listEntries();

        addressBook.removeEntry("Person H");
        addressBook.removeEntry("Person X");
        addressBook.updateEntry("Person A", "Person A Updated", "987-6543");
        addressBook.updateEntry("Person G", "Person G Updated", "987-653");
        addressBook.updateEntry("Person Z", "Person Z Updated", "535-5425");

        addressBook.listEntries();
    }
}
