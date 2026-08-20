/**
 * A single generic-knowledge entry: a term, a supporting statement about
 * that term, and a confidence score for how reliable the statement is.
 * Ordered by term so instances can be stored in a binary search tree.
 */
public class Statements implements Comparable<Statements>
{
    private String term;
    private String sentence;
    private float score;

    public Statements(String term, String sentence, float score)
    {
        this.term = term;
        this.sentence = sentence;
        this.score = score;
    }

    public String getTerm()
    {
        return term;
    }

    public String getSentence()
    {
        return sentence;
    }

    public float getScore()
    {
        return score;
    }

    /**
     * Orders statements by term, so a tree keyed on this type can be
     * searched by term alone (see {@link #Statements(String, String, float)}
     * callers that pass {@code null}/{@code 0} for sentence/score on lookup).
     */
    public int compareTo(Statements other)
    {
        return this.term.compareTo(other.term);
    }
}
