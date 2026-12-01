class TimeMap {
    Map<String, List<Integer>> keyTimestampMap;
    Map<String, Map<Integer, String>> keyTimestampValueMap;
    public TimeMap() {
        keyTimestampMap = new HashMap<>();
        keyTimestampValueMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!keyTimestampMap.containsKey(key)) {
            keyTimestampMap.put(key, new ArrayList<>());
            keyTimestampValueMap.put(key, new HashMap<>());
        }
        keyTimestampMap.get(key).add(timestamp);
        keyTimestampValueMap.get(key).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if(!keyTimestampValueMap.containsKey(key)) {
            return "";
        }

        List<Integer> timestamps = keyTimestampMap.get(key);
        if(timestamps.contains(timestamp)) {
            return keyTimestampValueMap.get(key).get(timestamp);
        } else {
            int t = binarySearchNextTimestamp(timestamps, timestamp);
            return t == -1 ? "" : keyTimestampValueMap.get(key).get(t);
        }
    }

    private int binarySearchNextTimestamp(List<Integer> timestamps, int timestamp) {
        int start = 0; int end = timestamps.size();


        while(start < end) {
            int mid = start + (end -start)/2;
            if(timestamps.get(mid) > timestamp) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        
        // start is the first index whose timestamp is greater than the request.
        return start == 0 ? -1 : timestamps.get(start -1);
    }
}
