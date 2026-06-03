class Pair {
    public int timeStamp;
    public String value;
    public Pair (int timeStamp, String value) {
        this.timeStamp = timeStamp;
        this.value = value;
    }
}

class TimeMap {

    Map<String, ArrayList<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) {
            map.put(key, new ArrayList<Pair>());
        }
        ArrayList<Pair> list = map.get(key);
        list.add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }

        ArrayList<Pair> list = map.get(key);
        Optional<Pair> pair = binarySearch(list, timestamp);
        if (pair.isEmpty()) {
            return "";
        }

        return pair.get().value;
    }

    private Optional<Pair> binarySearch(ArrayList<Pair> list, int timeStamp) {
        int low = 0, high = list.size() - 1, matchIdx = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Pair curr = list.get(mid);
            if (curr.timeStamp <= timeStamp) {
                matchIdx = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (matchIdx == -1) {
            return Optional.empty();
        }    

        return Optional.of(list.get(matchIdx));
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */