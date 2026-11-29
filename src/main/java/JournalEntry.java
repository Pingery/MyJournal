package main.java;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class JournalEntry {
    private LocalDateTime dateCreated;
    private ArrayList<JournalSection> sections;

    /* These few lines of code may seem insignificant but it's essential for what I wanted to accomplish in this
    journal project. I wanted a way for the program to automatically date the entry so that the user didn't have to.
    Using this Java class allows for the program to pull the local time from the user's device and date the entry without
    the user's help.
     */
    public JournalEntry() {
        this.dateCreated = LocalDateTime.now();
        this.sections = new ArrayList<>();
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public ArrayList<JournalSection> getSections() {
        return sections;
    }

    public void addSection(JournalSection section) {
        sections.add(section);
    }

    public void removeSection(JournalSection section) {
        sections.remove(section);
    }
}
