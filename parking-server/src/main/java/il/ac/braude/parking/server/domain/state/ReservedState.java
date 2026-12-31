package il.ac.braude.parking.server.domain.state;

import il.ac.braude.parking.common.ParkingSpotDTO;

/**
 * State representing a RESERVED parking spot.
 */
public class ReservedState implements ParkingSpotState {

    @Override
    public String name() {
        return "RESERVED";
    }

    @Override
    public boolean canReserve() {
        return false;
    }

    @Override
    public ParkingSpotDTO reserve(ParkingSpotDTO current, String studentId) {
        throw new IllegalStateException("Spot " + current.spotId() + " is already RESERVED by " + current.reservedBy());
    }

    @Override
    public ParkingSpotDTO release(ParkingSpotDTO current, String studentId) {
        // TODO 1b: only the student who reserved the spot may release it
        if (studentId == null || !studentId.equals(current.reservedBy())) {
            throw new IllegalStateException("Spot " + current.spotId() + " is reserved by " + current.reservedBy()
                    + ", not by " + studentId);
        }
        return new ParkingSpotDTO(current.spotId(), current.zoneName(), "AVAILABLE", null, current.version() + 1);
    }

    @Override
    public ParkingSpotDTO markMaintenance(ParkingSpotDTO current) {
        throw new IllegalStateException("Cannot place a RESERVED spot (" + current.spotId() + ") into MAINTENANCE");
    }

    @Override
    public ParkingSpotDTO restoreAvailable(ParkingSpotDTO current) {
        throw new IllegalStateException("Reserved spot " + current.spotId() + " must be released by its owner");
    }
}
