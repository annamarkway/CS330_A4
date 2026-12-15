package edu.oop.guild.model;

/** The kinds of package the guild ships, each with a readable label. */
public enum PackageType {
    FOOD("Snack crate"),
    POTION("Potion case"),
    ARTIFACT("Ancient artifact");

    private final String label;

    PackageType(String label) {
        this.label = label;
    }

    /** @return the label printed on the package, e.g. "Potion case" */
    public String label() {
        return label;
    }
}
