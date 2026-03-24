/**
 * Any class that implements this interface can produce a one-line
 * text summary of itself. Currently used by Transaction.
 *
 * @author Abdulrehman
 */
public interface Reportable {

    /**
     * Returns a one-line summary of this object's data.
     *
     * @return formatted summary string
     */
    public String getSummary();
}
