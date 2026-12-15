package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GuildLog {

    private static final GuildLog INSTANCE = new GuildLog();

    private final List<String> entries = new ArrayList<>();

    private GuildLog() {
    }

    public static GuildLog getInstance() {
        return INSTANCE;
    }

    public void record(String record) {

    	if (record == null) {
    		throw new NullPointerException();
    	}
    	entries.add(record);
    }

    public int size() {
        return entries.size();
    }

    public List<String> entries() {
        return Collections.unmodifiableList(entries);
    }

    public void clear() {
        entries.clear();
    }

}