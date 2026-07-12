package mk.ukim.finki.wp.jan2025g1.model.exceptions;

public class InvalidArchaeologicalSiteIdException extends RuntimeException {
    public InvalidArchaeologicalSiteIdException(Long archaeologicalSiteId) {
        super(String.format("Archaeological Site with id %d does not exist.", archaeologicalSiteId));

    }
}