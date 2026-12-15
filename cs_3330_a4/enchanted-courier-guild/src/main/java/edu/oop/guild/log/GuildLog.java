package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton log of every delivery plan the guild makes.
 * There is only one log; get it with getInstance().
 */
public class GuildLog {

    // The single shared instance, created when the class is loaded.
    private static final GuildLog INSTANCE = new GuildLog();

    // Log entries, in the order they were recorded.
    private final List<String> entries = new ArrayList<>();

    // Private so no other class can create a second log.
    private GuildLog() {
    }

    /** @return the one shared GuildLog */
    public static GuildLog getInstance() {
        return INSTANCE;
    }

    /**
     * Adds an entry to the log.
     *
     * @param record the text to add
     * @throws NullPointerException if record is null
     */
    public void record(String record) {

    	if (record == null) {
    		throw new NullPointerException();
    	}
    	entries.add(record);
    }

    /** @return the number of entries recorded */
    public int size() {
        return entries.size();
    }

    /** @return a read-only view of the entries, oldest first */
    public List<String> entries() {
        return Collections.unmodifiableList(entries);
    }

    /** Removes all entries. Useful for resetting the shared log between tests. */
    public void clear() {
        entries.clear();
    }

}