// 981. Time Based Key-Value Store

package SearchingAndSorting;

import java.util.*;

public class TimeMap {
    static  class TimeValue {
        String value;
        int timestamp;

        TimeValue(String value, int timestamp){
            this.value = value;
            this.timestamp = timestamp;
        }
    }
    
    private Map<String, List<TimeValue>> store;

    public TimeMap() {
        // Hashmap initialize 
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        store.putIfAbsent(key, new ArrayList<>());

        store.get(key).add(new TimeValue(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        String res = "";

        List<TimeValue> values = store.getOrDefault(key, new ArrayList<>());

        int left = 0, right = values.size()-1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(values.get(mid).timestamp <= timestamp){
                res = values.get(mid).value;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return res;
    }    
}

class Main {
    public static void main(String[] args) {

        TimeMap timeMap = new TimeMap();

        timeMap.set("foo", "bar", 1);

        System.out.println(timeMap.get("foo", 1)); // bar
        System.out.println(timeMap.get("foo", 3)); // bar

        timeMap.set("foo", "bar2", 4);

        System.out.println(timeMap.get("foo", 4)); // bar2
        System.out.println(timeMap.get("foo", 5)); // bar2

        System.out.println(timeMap.get("foo", 0)); // empty string
        System.out.println(timeMap.get("unknown", 5)); // empty string
    }
}