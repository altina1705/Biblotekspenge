import java.util.ArrayList;

class Title {
    String title;
    String literatureType;
    static final double RATE = 0.067574;

    Title(String title, String literatureType) {
        this.title = title;
        this.literatureType = literatureType;
    }

    double convertLiteratureType() {
        switch (literatureType.toUpperCase()) {
            case "BI":
            case "TE":
                return 3;
            case "LYRIK":
                return 6;
            case "SKØN":
                return 1.7;
            case "FAG":
                return 1;
            default:
                return 1;
        }
    }

    double calculateRoyalty() {
        return calculatePoints() * RATE;
    }

    double calculatePoints() { return 0; } // "bliver overskrevet i underklasser"
}

class PrintedBook extends Title {
    int pages, copies;

    PrintedBook(String title, String type, int copies, int pages) {
        super(title, type);
        this.pages = pages;
        this.copies = copies;
    }

    double calculatePoints() {
        return pages * convertLiteratureType() * copies;
    }
}

class AudioBook extends Title {
    int minutes, copies;

    AudioBook(String title, String type, int copies, int minutes) {
        super(title, type);
        this.minutes = minutes;
        this.copies = copies;
    }

    double calculatePoints() {
        return (minutes * 0.5) * convertLiteratureType() * copies;
    }
}

class Author {
    String name;
    ArrayList<Title> titles = new ArrayList<>();

    Author(String name) { this.name = name; }

    void addTitle(Title t) { titles.add(t); }

    double calculateRoyalties() {
        double sum = 0;
        for (Title t : titles) sum += t.calculateRoyalty();
        return Math.round(sum * 100.0) / 100.0; // "runder til 2 decimaler"
    }
}

public class LibraryRoyaltyCalculator {
    public static void main(String[] args) {
        Author olga = new Author("Olga Ravn");

        // "Printet bog"
        olga.addTitle(new PrintedBook("Celestine (print)", "SKØN", 140, 166));

        // "Lydbog"
        olga.addTitle(new AudioBook("Celestine (audio)", "SKØN", 140, 192));

        double total = olga.calculateRoyalties();
        System.out.println(olga.name + ": " + total + "kr");
    }
}
