/**
 * Any class that implements this interface can produce a one-line
 * text summary of itself. Currently used by Transaction.
 *
 * @author Abdulrehman
 */
public interface Reportable {
    public String getSummary();
}
