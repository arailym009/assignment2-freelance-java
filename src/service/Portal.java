package service;

import model.Freelancer;
import model.JobListing;
import model.PortalItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Portal {
    private List<PortalItem> items = new ArrayList<>();

    public void addItem(PortalItem item) {
        items.add(item);
    }

    public List<PortalItem> getAll() {
        return items;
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
        String q = text.toLowerCase();
        for (PortalItem item : items) {
            if (item.getName().toLowerCase().contains(q)) {
                found.add(item);
            }
        }
        return found;
    }

    public List<PortalItem> sortByName() {
        List<PortalItem> copy = new ArrayList<>(items);
        copy.sort(Comparator.comparing(PortalItem::getName));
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
