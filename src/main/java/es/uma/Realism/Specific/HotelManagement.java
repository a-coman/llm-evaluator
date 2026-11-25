package es.uma.Realism.Specific;

import es.uma.ProjectPaths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import es.uma.Utils;
import es.uma.Realism.IMetrics;
import es.uma.Realism.Utilities;

public class HotelManagement implements IMetrics {

    private int validCheckInDate, validCheckOutDate;
    private ArrayList<String> invalidCheckInDates, invalidCheckOutDates;
    private int totalDates;

    public HotelManagement() {
        validCheckInDate = 0;
        validCheckOutDate = 0;
        totalDates = 0;
        invalidCheckInDates = new ArrayList<>();
        invalidCheckOutDates = new ArrayList<>();
    }
    
    @Override
    public void calculate(String diagramPath, String instancePath) {
        String instance = Utils.readFile(instancePath);
        String pairsPattern = "!\\s*insert\\s*\\(\\s*(\\w+)\\s*,\\s*(\\w+)\\s*\\)\\s*into\\s*BookingRoomReservation";
        String bookingsPattern = "!\\s*(\\w+)\\.(startDate|endDate)\\s*:=\\s*'([^']*)'";
        String reservationsPattern = "!\\s*(\\w+)\\.(checkInDate|checkOutDate)\\s*:=\\s*'([^']*)'";

        // A booking can hold several room reservations, so keep every (booking, reservation) pair
        List<String[]> pairs = new ArrayList<>();
        Matcher pairMatcher = Pattern.compile(pairsPattern).matcher(instance);
        while (pairMatcher.find()) {
            pairs.add(new String[] { pairMatcher.group(1), pairMatcher.group(2) });
        }
        Map<String, Map<String, String>> bookings = Utilities.getMap(instance, bookingsPattern);
        Map<String, Map<String, String>> reservations = Utilities.getMap(instance, reservationsPattern);

        System.out.println("Bookings: " + bookings);
        System.out.println("Reservations: " + reservations);
        System.out.println("Pairs: " + pairs);

        if (pairs.isEmpty() || bookings.isEmpty() || reservations.isEmpty()) {
            return;
        }

        pairs.forEach(pair -> {
            Map<String, String> booking = bookings.get(pair[0]);
            Map<String, String> reservation = reservations.get(pair[1]);

            if (booking == null || reservation == null) {
                return;
            }

            String startDateStr = booking.get("startDate");
            String endDateStr = booking.get("endDate");
            String checkInDateStr = reservation.get("checkInDate");
            String checkOutDateStr = reservation.get("checkOutDate");

            if (startDateStr != null && endDateStr != null && checkInDateStr != null && checkOutDateStr != null) {

                LocalDate startDate = Utilities.parseDate(startDateStr);
                LocalDate endDate = Utilities.parseDate(endDateStr);
                LocalDate checkInDate = Utilities.parseDate(checkInDateStr);
                LocalDate checkOutDate = Utilities.parseDate(checkOutDateStr);

                totalDates++;

                // Empty or unreadable dates count as failures
                if (checkInDate != null && startDate != null && checkInDate.compareTo(startDate) >= 0) {
                    validCheckInDate++;
                } else {
                    invalidCheckInDates.add(checkInDateStr + " !>= " + startDateStr);
                }
                
                if (checkOutDate != null && endDate != null && checkOutDate.compareTo(endDate) <= 0) {
                    validCheckOutDate++;
                } else {
                    invalidCheckOutDates.add(checkOutDateStr + " !<= " + endDateStr);
                }
            }

        });        

    }

    @Override
    public void aggregate(IMetrics otherMetrics) {
        if (!(otherMetrics instanceof HotelManagement)) {
            return;
        }
        
        HotelManagement other = (HotelManagement) otherMetrics;
        this.validCheckInDate += other.validCheckInDate;
        this.validCheckOutDate += other.validCheckOutDate;
        this.totalDates += other.totalDates;

        this.invalidCheckInDates.addAll(other.invalidCheckInDates);
        this.invalidCheckOutDates.addAll(other.invalidCheckOutDates);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("| HotelManagement | Invalid | Total | Failure (%) | \n");
        sb.append("|---|---|---|---| \n");
        sb.append(Utilities.formatMetricRow("checkInDate >= startDate", totalDates - validCheckInDate, totalDates))
          .append(Utilities.formatMetricRow("checkOutDate <= endDate", totalDates - validCheckOutDate, totalDates));
        
        sb.append(Utilities.getStringList("Invalid checkInDate >= startDate", invalidCheckInDates));
        sb.append(Utilities.getStringList("Invalid checkOutDate <= endDate", invalidCheckOutDates));
        return sb.toString();
    }

    // Main for testing purposes
    public static void main(String[] args) {
        String instancePath = ProjectPaths.datasetTypeRoot("GPT_4O", "CoT") + "hotelmanagement/10-03-2026--19-15-06/gen1/baseline.soil";
        HotelManagement hotelManagement = new HotelManagement();
        hotelManagement.calculate("diagramPath", instancePath);
        System.out.println(hotelManagement);
    }
    
}
