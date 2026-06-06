class Pair {
    int snapId;
    int val;
    public Pair(int snapId, int val) {
        this.snapId = snapId;
        this.val = val;
    }
}

class SnapshotArray {

    private int snapId = 0;

    List<List<Pair>> list;

    public SnapshotArray(int length) {
        list = new ArrayList<>();

        for (int i=0; i<length; i++) {
            list.add(new ArrayList<Pair>());
        }

        for (int i=0; i<length; i++) {
            list.get(i).add(new Pair(0, 0));
        }
    }
    
    public void set(int index, int val) {
        list.get(index).add(new Pair(snapId, val));
    }
    
    public int snap() {
        return this.snapId++;
    }
    
    public int get(int index, int snap_id) {
        int low = 0, high = list.get(index).size() - 1;
        int res = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (list.get(index).get(mid).snapId <= snap_id) {
                res = list.get(index).get(mid).val;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return res;
    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray obj = new SnapshotArray(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */