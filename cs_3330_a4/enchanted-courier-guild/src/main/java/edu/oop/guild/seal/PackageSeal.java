package edu.oop.guild.seal;

/** A decorative seal applied to a package label. Each realm has its own style. */
public interface PackageSeal {
    /**
     * Wraps a label in this seal's decoration.
     *
     * @param label the label to seal
     * @return the decorated label
     */
    String apply(String label);

    /** @return how sturdy the seal is; higher is stronger */
    int durability();
}
