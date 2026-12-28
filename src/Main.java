import model.Freelancer;
import model.JobListing;
import model.PortalItem;
import service.Portal;

public class Main {
    public static void main(String[] args) {
        Portal portal = new Portal();

        portal.addItem(new JobListing(1, "Java REST API", "Java", 1200, true));
        portal.addItem(new JobListing(2, "Logo design", "Figma", 200, false));
        portal.addItem(new Freelancer(1, "Aruzhan", "Java", 30, 4.8));
        portal.addItem(new Freelancer(2, "Dias", "Figma", 20, 4.5));

        System.out.println("All items:");
        for (PortalItem item : portal.getAll()) {
            System.out.println(item);
        }

        System.out.println("\nOpen jobs:");
        for (JobListing job : portal.getOpenJobs()) {
            System.out.println(job);
        }

        System.out.println("\nSearch 'java':");
        for (PortalItem item : portal.searchByName("java")) {
            System.out.println(item);
        }

        System.out.println("\nSorted by name:");
        for (PortalItem item : portal.sortByName()) {
            System.out.println(item);
        }

        System.out.println("\nFreelancers by rating:");
        for (Freelancer f : portal.sortFreelancersByRating()) {
            System.out.println(f);
        }

        System.out.println("\nValidation check:");
        try {
            new Freelancer(3, "Test", "Java", -5, 4.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
