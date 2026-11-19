package inverted_index_by_using_hashtable;

public abstract  class AbstractHash<Key, Value> implements AdtHashTable <Key,Value>
{
	
	protected int size;
	protected double loadFactor;
	protected int capacity;
	protected HashEntries<Key,Value>[] entries;
	protected Boolean deleted;
	
	@Override
	public void put(Key K, Value V) 
	{
		
	}
	
	
	public AbstractHash(int capacity, double loadFactor) 
	{
		size=0;
		this.capacity=capacity;
		this.loadFactor=loadFactor;
		entries= new HashEntries[capacity];
		
	}
	
	public int resize(int capacity) 
	{
		
		capacity=2*capacity;
		while(!isPrime(capacity)) 
		{
			capacity++;
		}
		return capacity;
		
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
	
	protected int ssh() 
	{
		
	}
	
	protected int paf() 
	{
		
	}
	
	protected abstract int getNextIndex(Key key, int attempt);
	
	
	
}
