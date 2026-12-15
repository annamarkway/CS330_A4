package edu.oop.guild.seal;

import java.util.Objects;

/** Underground realm seal: frames the label with glowing ◆ stones. */
public class GlowStoneSeal implements PackageSeal {
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label must not be null");
        return "◆ " + label + " ◆";
    }

    @Override
    public int durability() {
        return 12;
    }
}
