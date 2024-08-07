package persistence;

import org.json.JSONObject;

// Represents an object that can be written as a JSON object
// NOTE: Writable interface adapted from CPSC 210 JsonSerializationDemo 
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
