import java.util.*;

// Main Class FIRST
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Reference> list = new ArrayList<>();

        boolean running = true;

        while(running) {
            System.out.println("\n=== Smart Bibliography / Citation Organizer ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Journal");
            System.out.println("3. Add Website");
            System.out.println("4. List References");
            System.out.println("5. Generate Citations");
            System.out.println("6. Search by Author");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch) {
                case 1:
                    System.out.print("Author: ");
                    String ba = sc.nextLine();
                    System.out.print("Title: ");
                    String bt = sc.nextLine();
                    System.out.print("Year: ");
                    int by = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Publisher: ");
                    String bp = sc.nextLine();

                    list.add(new Book(ba, bt, by, bp));
                    System.out.println("Reference added successfully!");
                    break;

                case 2:
                    System.out.print("Author: ");
                    String ja = sc.nextLine();
                    System.out.print("Title: ");
                    String jt = sc.nextLine();
                    System.out.print("Year: ");
                    int jy = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Journal Name: ");
                    String jn = sc.nextLine();
                    System.out.print("Volume: ");
                    int jv = sc.nextInt();
                    sc.nextLine();

                    list.add(new Journal(ja, jt, jy, jn, jv));
                    System.out.println("Reference added successfully!");
                    break;

                case 3:
                    System.out.print("Author: ");
                    String wa = sc.nextLine();
                    System.out.print("Title: ");
                    String wt = sc.nextLine();
                    System.out.print("Year: ");
                    int wy = sc.nextInt();
                    sc.nextLine();
                    System.out.print("URL: ");
                    String url = sc.nextLine();

                    list.add(new Website(wa, wt, wy, url));
                    System.out.println("Reference added successfully!");
                    break;

                case 4:
                    if(list.isEmpty()) {
                        System.out.println("No references found.");
                    } else {
                        for(int i = 0; i < list.size(); i++) {
                            Reference r = list.get(i);
                            System.out.println((i+1) + ". " + r.getTitle() + " by " + r.getAuthor());
                        }
                    }
                    break;

                case 5:
                    if(list.isEmpty()) {
                        System.out.println("No references to generate citations.");
                    } else {
                        System.out.print("Enter style (APA/MLA): ");
                        String style = sc.nextLine();

                        System.out.println("Citations (" + style + " style):");
                        for(Reference r : list) {
                            System.out.println(r.getCitation(style));
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter author name: ");
                    String name = sc.nextLine();

                    boolean found = false;
                    for(Reference r : list) {
                        if(r.getAuthor().equalsIgnoreCase(name)) {
                            System.out.println(r.getTitle() + " (" + r.year + ")");
                            found = true;
                        }
                    }
                    if(!found) {
                        System.out.println("No references found for author: " + name);
                    }
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}

// Abstract Class
abstract class Reference {
    protected String author, title;
    protected int year;

    public Reference(String author, String title, int year) {
        this.author = author;
        this.title = title;
        this.year = year;
    }

    public abstract String getCitation(String style);

    public String getAuthor() { return author; }
    public String getTitle() { return title; }
}

// Book Class
class Book extends Reference {
    private String publisher;

    public Book(String author, String title, int year, String publisher) {
        super(author, title, year);
        this.publisher = publisher;
    }

    public String getCitation(String style) {
        if(style.equalsIgnoreCase("APA")) {
            return author + " (" + year + "). " + title + ". " + publisher + ".";
        } else if(style.equalsIgnoreCase("MLA")) {
            return author + ". " + title + ". " + publisher + ", " + year + ".";
        }
        return title;
    }
}

// Journal Class
class Journal extends Reference {
    private String journalName;
    private int volume;

    public Journal(String author, String title, int year, String journalName, int volume) {
        super(author, title, year);
        this.journalName = journalName;
        this.volume = volume;
    }

    public String getCitation(String style) {
        if(style.equalsIgnoreCase("APA")) {
            return author + " (" + year + "). " + title + ". " + journalName + ", " + volume + ".";
        } else if(style.equalsIgnoreCase("MLA")) {
            return author + ". " + title + ". " + journalName + ", vol. " + volume + ", " + year + ".";
        }
        return title;
    }
}

// Website Class
class Website extends Reference {
    private String url;

    public Website(String author, String title, int year, String url) {
        super(author, title, year);
        this.url = url;
    }

    public String getCitation(String style) {
        if(style.equalsIgnoreCase("APA")) {
            return author + " (" + year + "). " + title + ". Retrieved from " + url;
        } else if(style.equalsIgnoreCase("MLA")) {
            return author + ". " + title + ". " + url + ". Accessed " + year + ".";
        }
        return title;
    }
}