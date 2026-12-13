
package ie.dbs.skillpath.exception;

// Custom exception used when a requested resource cannot be found.
// Extending RuntimeException makes this an unchecked exception.
public class ResourceNotFoundException extends RuntimeException {

    // Constructor accepts an error message describing what was not found.
    public ResourceNotFoundException(String message) {

        // Passes the message to the parent RuntimeException class.
        // This allows the message to be retrieved using getMessage().
        super(message);
    }
}
