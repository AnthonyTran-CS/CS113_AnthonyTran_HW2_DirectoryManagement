public class DirectoryEntry {
    private String name;
    private String number;

    public DirectoryEntry(String name, String number) {
        try {
            setName(name);
            setNumber(number);
        }
        catch (IllegalArgumentException e) {
            this.name = "";
            this.number = "";
        }
    }

    public void setName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException();
        }

        this.name = name;
    }

    public void setNumber(String number) {
        if (number.isEmpty() || number.length() != 8) {
            throw new IllegalArgumentException();
        }

        for (int i = 0; i < 8; i++) {
            if (i == 3) {
                if (number.charAt(3) != '-') {
                    throw new IllegalArgumentException();
                }
            }
            else {
                if (!Character.isDigit(number.charAt(i))) {
                    throw new IllegalArgumentException();
                }
            }
        }

        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Name: " + name + '\n' + "Number: " + number;
    }
}
