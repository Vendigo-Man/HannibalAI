package com.vendigoman.hannibalai.memory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * The memory Hannibal keeps for one player in one saved world.
 */
public final class PlayerMemory {
    private int relationship = 0;
    private int meetings = 0;
    private int declinedConversations = 0;
    private long lastMeetingGameTime = -1L;
    private String lastTopic = "";
    private String lastResponse = "";
    private boolean dialoguePending = false;
    private final Set<String> knownTopics = new LinkedHashSet<>();

    public int getRelationship() {
        return relationship;
    }

    public int getMeetings() {
        return meetings;
    }

    public int getDeclinedConversations() {
        return declinedConversations;
    }

    public long getLastMeetingGameTime() {
        return lastMeetingGameTime;
    }

    public String getLastTopic() {
        return lastTopic;
    }

    public String getLastResponse() {
        return lastResponse;
    }

    public boolean isDialoguePending() {
        return dialoguePending;
    }

    public void beginDialogue() {
        dialoguePending = true;
    }

    public void completeDialogue() {
        dialoguePending = false;
    }

    public Set<String> getKnownTopics() {
        return Set.copyOf(knownTopics);
    }

    public boolean knowsTopic(String topic) {
        return knownTopics.contains(topic);
    }

    public void recordMeeting(long gameTime) {
        meetings++;
        lastMeetingGameTime = gameTime;
    }

    /**
     * Remembers a subject. Returns true only the first time the player
     * chooses this subject, so repeating the same option cannot farm trust.
     */
    public boolean rememberTopic(String topic) {
        boolean isNew = knownTopics.add(topic);
        lastTopic = topic;
        lastResponse = topic;
        return isNew;
    }

    public void recordQuietResponse() {
        declinedConversations++;
        lastResponse = "quiet";
    }

    public void addRelationship(int amount) {
        relationship = Math.max(-50, Math.min(50, relationship + amount));
    }

    public String getLastTopicDisplay() {
        return switch (lastTopic) {
            case "books" -> "книгах";
            case "music" -> "музыке";
            case "art" -> "искусстве";
            default -> "наших беседах";
        };
    }

    public String getKnownTopicsDisplay() {
        if (knownTopics.isEmpty()) {
            return "пока не обсуждали";
        }

        return knownTopics.stream()
                .map(topic -> switch (topic) {
                    case "books" -> "книги";
                    case "music" -> "музыка";
                    case "art" -> "искусство";
                    default -> topic;
                })
                .reduce((a, b) -> a + ", " + b)
                .orElse("пока не обсуждали");
    }

    CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Relationship", relationship);
        tag.putInt("Meetings", meetings);
        tag.putInt("DeclinedConversations", declinedConversations);
        tag.putLong("LastMeetingGameTime", lastMeetingGameTime);
        tag.putString("LastTopic", lastTopic);
        tag.putString("LastResponse", lastResponse);
        tag.putBoolean("DialoguePending", dialoguePending);

        ListTag topics = new ListTag();
        for (String topic : knownTopics) {
            topics.add(net.minecraft.nbt.StringTag.valueOf(topic));
        }
        tag.put("KnownTopics", topics);
        return tag;
    }

    static PlayerMemory load(CompoundTag tag) {
        PlayerMemory memory = new PlayerMemory();
        memory.relationship = Math.max(-50, Math.min(50, tag.getInt("Relationship")));
        memory.meetings = Math.max(0, tag.getInt("Meetings"));
        memory.declinedConversations = Math.max(0, tag.getInt("DeclinedConversations"));
        memory.lastMeetingGameTime = tag.getLong("LastMeetingGameTime");
        memory.lastTopic = tag.getString("LastTopic");
        memory.lastResponse = tag.getString("LastResponse");
        memory.dialoguePending = tag.getBoolean("DialoguePending");

        ListTag topics = tag.getList("KnownTopics", Tag.TAG_STRING);
        for (int i = 0; i < topics.size(); i++) {
            memory.knownTopics.add(topics.getString(i));
        }
        return memory;
    }
}
