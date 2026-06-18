class Solution {
    public double angleClock(int hour, int minutes) {
        double h = ((hour % 12) + minutes / 60.0) * 30;
        double m = minutes * 6;
        
        double deg = Math.abs(h - m);
        
        return Math.min(deg, 360-deg);
    }
}