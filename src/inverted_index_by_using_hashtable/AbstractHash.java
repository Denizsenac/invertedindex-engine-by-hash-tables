package inverted_index_by_using_hashtable;

public abstract  class AbstractHash<Key, Value> implements AdtHashTable <Key,Value>
{
	
	protected int size;
	protected double loadFactor;
	protected int capacity;
	protected HashEntries<Key,Value>[] entries;
	
	
	protected int collisionCount = 0;
	
	@Override
	public void put(Key K, Value V) 
	{
		try {
	        
	        if (((double) size / capacity) >= loadFactor) 
	        {
	            resize(capacity);
	        }
	        
		} catch (IllegalArgumentException e) {
	        System.err.println("Error in put(): " + e.getMessage());
	        return;
	    }

	    if (((double) size / capacity) >= loadFactor) 
	    {
	        resize(capacity);
	    }

	    int firstDeleted = -1;
	    int collisions = 0;

	    for (int attempt = 0; attempt < capacity; attempt++) 
	    {
	        int idx = getNextIndex(K, attempt);

	        if (entries[idx] == null) 
	        {
	            int target = idx;
	            if (firstDeleted != -1) target = firstDeleted;
	            entries[target] = new HashEntries(K, V);
	            size++;
	            collisionCount += collisions;
	            return;
	        }
	        if (entries[idx].getterDeleted()) 
	        {
	            if (firstDeleted == -1) firstDeleted = idx;
	        }
	        else if (K.equals(entries[idx].getterKey())) 
	        {
	            entries[idx].setterValue(V);
	            return;
	        }
	        else 
	        {
	            collisions++;
	        }
	    }

	    if (firstDeleted != -1) 
	    {
	        entries[firstDeleted] = new HashEntries(K, V);
	        size++;
	        collisionCount += collisions;
	        return;
	    }
	    resize(capacity);
	    put(K, V);
		
		
	    
		}
	
	
	
	@Override
	public Value remove(Key K) 
	{
	    for (int attempt = 0; attempt < capacity; attempt++) 
	    {
	        int index = getNextIndex(K, attempt);
	        if (entries[index] == null) 
	        {
	            return null;
	        }
	        if (!entries[index].getterDeleted() && entries[index].getterKey().equals(K)) 
	        {
	            Value removedValue = entries[index].getterVal();
	            entries[index].setterDeleted(true);
	            
	            size--;
	            return removedValue;
	        }
	    }
	    return null;
	}
	
	
	public AbstractHash(int capacity, double loadFactor) 
	{
		while (!isPrime(capacity)) 
			{
			capacity++; 
			}
		size=0;
		this.capacity=capacity;
		this.loadFactor=loadFactor;
		
		entries= new HashEntries[capacity];
		
	}
	
	@Override
	public void resize(int cap) 
	{
		int oldcap=cap;
		HashEntries<Key,Value> oldEntries[]=entries;
		cap=2*cap;
		while(!isPrime(cap)) 
		{
			cap++;
		}	
		
		capacity=cap;
		
		this.entries = new HashEntries[cap];
	    this.size = 0;
	    this.collisionCount = 0;
		
	    rehash(oldEntries,oldcap);
	    
	}
	
	private void rehash(HashEntries<Key, Value>[] oldEntries, int oldCapacity) 
	{
	    for (int i = 0; i < oldCapacity; i++) 
	    {
	        if (oldEntries[i] != null && !oldEntries[i].getterDeleted()) 
	        {
	            put(oldEntries[i].getterKey(), oldEntries[i].getterVal());
	        }
	    }
	}
	
	
	@Override
	public int size() 
	{
		return size;
	};
	
	@Override
	public Boolean isEmpty() 
	{
		if (size==0) 
		{
			return true;
		}
		else {return false;}
	}
	
	@Override
	public Value get(Key K) 
	{
	    
	    for (int attempt = 0; attempt < capacity; attempt++) 
	    {
	        
	        int index = getNextIndex(K, attempt);
	        if (entries[index] == null) 
	        {
	            return null; 
	        }

	        if (!entries[index].getterDeleted() && entries[index].getterKey().equals(K)) 
	        {
	            return entries[index].getterVal(); 
	        }

	    }

	    
	    return null; 
	}
	
	
	private boolean isPrime(int n) {
	    if (n <= 1) return false;
	    for (int i = 2; i * i <= n; i++) {
	        if (n % i == 0) {
	            return false; 
	        }
	    }
	    return true; 
	}
	
	protected int ssf(String word) 
    {
        word = word.toLowerCase();
        int sum = 0;
        for (int i = 0; i < word.length(); i++) 
        {
            char c = word.charAt(i);
            if (c >= 'a' && c <= 'z') 
            {
                sum += (c - 'a' + 1);
            }
            else if (c >= '0' && c <= '9') 
            {
                sum += (c - '0' + 27);
            }
        }
        return Math.abs(sum);
    }
    
    protected int paf(String word) 
    {
        word = word.toLowerCase();
        int paf = 0; 
        int constant = 33;
        for (int i = 0; i < word.length(); i++) 
        {
            char c = word.charAt(i);
            int numValue = 0;
            if (c >= 'a' && c <= 'z') 
            {
                numValue = c - 'a' + 1;
            }
            else if (c >= '0' && c <= '9') 
            {
                numValue = c - '0' + 27;
            }
            if (numValue > 0) 
            {
                paf = (constant * paf) + numValue;
                paf = paf % capacity;
            }
        }
        return Math.abs(paf);
    }
	
	protected abstract int getNextIndex(Key key, int attempt);

	@Override
	public int getCollisionCount() {
	    return collisionCount;
	}
	
	
	
	
}
