package model;

import java.util.Objects;

public class Freelancer extends PortalItem {
    private String skill;
    private double rate;
    private double rating;

    public Freelancer(int id, String name, String skill, double rate, double rating) {
        super(id, name);
        setSkill(skill);
        setRate(rate);
        setRating(rating);
    }

    public String getSkill() {
        return skill;
    }

    public double getRate() {
        return rate;
    }

    public double getRating() {
        return rating;
    }

    public void setSkill(String skill) {
        if (skill == null || skill.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill cannot be empty");
        }
        this.skill = skill.trim();
    }

    public void setRate(double rate) {
        if (Double.isNaN(rate) || rate < 0) {
            throw new IllegalArgumentException("Rate < 0");
        }
        this.rate = rate;
    }

    public void setRating(double rating) {
        if (Double.isNaN(rating) || rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be 0..5");
        }
        this.rating = rating;
    }

    @Override
    public String getType() {
        return "Freelancer";
    }

    @Override
    public String toString() {
        return super.toString() + ", skill=" + skill + ", rate=" + rate + ", rating=" + rating;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!super.equals(o)) return false;
        if (getClass() != o.getClass()) return false;
        Freelancer that = (Freelancer) o;
        return Double.compare(that.rate, rate) == 0
                && Double.compare(that.rating, rating) == 0
                && Objects.equals(skill, that.skill);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), skill, rate, rating);
    }
}
    
