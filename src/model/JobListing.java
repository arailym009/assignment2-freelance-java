package model;

import java.util.Objects;

public class JobListing extends PortalItem {
    private String skill;
    private double budget;
    private boolean isOpen;

    public JobListing(int id, String name, String skill, double budget, boolean isOpen) {
        super(id, name);
        setSkill(skill);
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

    public void setSkill(String skill) {
        if (skill == null || skill.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill cannot be empty");
        }
        this.skill = skill.trim();
    }

    public void setBudget(double budget) {
        if (Double.isNaN(budget) || budget < 0) {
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
        if (this == o) return true;
        if (!super.equals(o)) return false;
        if (getClass() != o.getClass()) return false;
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
