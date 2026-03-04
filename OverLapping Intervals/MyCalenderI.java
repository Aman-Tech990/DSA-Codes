class MyCalendar {

    List<int[]> bookings;

    public MyCalendar() {
        this.bookings = new ArrayList<>();
    }
    
    public boolean book(int startTime, int endTime) {
        for (int[] event: bookings) {
            int existingStart = event[0];
            int existingEnd = event[1];

            if (startTime < existingEnd && endTime > existingStart) {
                return false;
            }
        }

        this.bookings.add(new int[]{startTime, endTime});
        return true;
    }
}
