package inverted_index_by_using_hashtable;

public class LinearProbingHash<Key, Value> extends AbstractHash<Key, Value> {

    private boolean usingpaf;

    public LinearProbingHash(int capacity, double loadFactor, boolean usingpaf) 
    {
        super(capacity, loadFactor);
        this.usingpaf = usingpaf;
    }

    @Override
    protected int getNextIndex(Key key, int attempt) 
    {
        String word = key.toString().toLowerCase();
        int hashCode;

        if (usingpaf) 
        {
            hashCode = paf(word);
        } 
        else 
        {
            hashCode = ssf(word);
        }
        return Math.abs((hashCode + attempt) % capacity);
        
    }
}