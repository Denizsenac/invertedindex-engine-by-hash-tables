package inverted_index_by_using_hashtable;

public interface AdtHashTable <Key,Value>{

	public int size();
	public void put(Key K, Value V);
	public Value get(Key k);
	public Value remove(Key K);
	public void resize(int capacity);
	public Boolean isEmpty();	
	int getCollisionCount();
}
