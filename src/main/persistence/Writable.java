package persistence;

import org.json.JSONObject;

// NOTE: classes and methods relating to data persistence are modelled after 
// JsonSerializationDemo provided to us as an example for phase 2.
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
