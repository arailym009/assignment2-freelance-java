package model;

import java.util.Objects;

public class JobListing extends PortalItem {
    private String skill;
    private double budget;
    private boolean isOpen;

    public JobListing(int id, String name, String skill, double budget, boolean isOpen) {
        super(id, name);
        this.skill = skill;
        setBudget(budget);
        this.isOpen = isOpen;
    }

    public String getSkill() {
        return skill;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setBudget(double budget) {
        if (budget < 0) {
            throw new IllegalArgumentException("Budget < 0");
        }
        this.budget = budget;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    @Override
    public String getType() {
        return "Job";
    }

    @Override
    public String toString() {
        return super.toString() + ", skill=" + skill + ", budget=" + budget + ", open=" + isOpen;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        JobListing that = (JobListing) o;
        return Double.compare(that.budget, budget) == 0
                && isOpen == that.isOpen
                && Objects.equals(skill, that.skill);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), skill, budget, isOpen);
    }
}
