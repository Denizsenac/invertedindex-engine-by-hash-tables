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
		int attempt=0;
		Boolean put=false;
		while (put==false) 
		{
			int controledIndex=getNextIndex(K,attempt);
			if(entries[controledIndex]==null) 
			{
				entries[controledIndex]=new HashEntries(K,V);
				put=true;
				size++;
			}
			else if(K.equals(entries[controledIndex].getterKey()))
			{
				
				{
					entries[controledIndex].setterValue((entries[controledIndex].getterVal()));
					put=true;
				}
			}
			else 
			{
				attempt++;
			}
		}
	}
	
	
	public AbstractHash(int capacity, double loadFactor) 
	{
		size=0;
		this.capacity=capacity;
		this.loadFactor=loadFactor;
		entries= new HashEntries[capacity];
		
	}
	
	public void resize(int capacity) 
	{
		
		capacity=2*capacity;
		while(!isPrime(capacity)) 
		{
			capacity++;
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
		word=word.toLowerCase();
		int ssh=0;
		for(int i=0;i<word.length();i++) 
		{
			ssh=ssh+word.charAt(i)-'a'+1;
		}
		return ssh;
	}
	
	protected int paf(String word) 
	{
		word=word.toLowerCase();
		int paf=0; 
		int constant=33;
		for(int i=0;i<word.length();i++) 
		{
			int numValue=word.charAt(i)-'a'+1;
			paf=(constant*paf)+numValue;
			paf=paf%capacity;
			
		}
	
		return paf;
	}
	
	protected abstract int getNextIndex(Key key, int attempt);
	
	
	
}
