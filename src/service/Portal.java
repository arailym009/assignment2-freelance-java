package service;

import model.Freelancer;
import model.JobListing;
import model.PortalItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Portal {
    private final List<PortalItem> items = new ArrayList<>();

    public void addItem(PortalItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }

    public List<PortalItem> getAll() {
        return new ArrayList<>(items);
    }

    public List<JobListing> getOpenJobs() {
        List<JobListing> result = new ArrayList<>();
        for (PortalItem item : items) {
            if (item instanceof JobListing) {
                JobListing job = (JobListing) item;
                if (job.isOpen()) {
                    result.add(job);
                }
            }
        }
        return result;
    }

    public List<PortalItem> searchByName(String text) {
        List<PortalItem> found = new ArrayList<>();
        if (text == null) {
            return found;
        }
        String q = text.trim().toLowerCase();
        for (PortalItem item : items) {
            if (item.getName().toLowerCase().contains(q)) {
                found.add(item);
            }
        }
        return found;
    }

    public List<PortalItem> sortByName() {
        List<PortalItem> copy = new ArrayList<>(items);
        copy.sort(Comparator.comparing(PortalItem::getName, String.CASE_INSENSITIVE_ORDER));
        return copy;
    }

    public List<Freelancer> sortFreelancersByRating() {
        List<Freelancer> list = new ArrayList<>();
        for (PortalItem item : items) {
            if (item instanceof Freelancer) {
                list.add((Freelancer) item);
            }
        }
        list.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));
        return list;
    }
}
