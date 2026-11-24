package inverted_index_by_using_hashtable;

public class DoubleHashingHash<Key, Value> extends AbstractHash<Key, Value> 
{
    private boolean usingpaf;
    private int q;
    private int qCapacity;

    public DoubleHashingHash(int capacity, double loadFactor, boolean usingpaf) 
    {
        super(capacity, loadFactor);
        this.usingpaf= usingpaf;
        this.q = findQ(capacity);
    }

    private int findQ(int n) 
    {
        for (int i = n - 1; i >= 2; i--) 
        {
            boolean prime = true;
            for (int j = 2; j * j <= i; j++) 
            {
                if (i % j == 0) 
                { 
                	prime = false; break; 
                }
            }
            if (prime) return i;
        }
        return 2;
    }

    private int dk(Key key) 
    {
        String word = key.toString().toLowerCase();
        int hashVal;
        if (usingpaf) 
        { 
        	hashVal = paf(word); 
        	}
        else 
        {
        	hashVal = ssf(word); 
        }
        if (qCapacity != capacity) 
        {
            q = findQ(capacity);
            qCapacity = capacity;
        }
        return q - (hashVal % q);
    }

    @Override
    protected int getNextIndex(Key key, int attempt) 
    {
        String word = key.toString().toLowerCase();
        int hashVal;
        if (usingpaf) 
        { 
        	hashVal = paf(word); 
        }
        else 
        { 
        	hashVal = ssf(word);
        }
        
        return Math.abs((hashVal + attempt * dk(key)) % capacity);
    }
    
    
    @Override
    public void resize(int cap) 
    {
        super.resize(cap);        
        this.q = findQ(capacity); 
    }
    
    
    
}