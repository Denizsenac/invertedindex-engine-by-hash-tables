package inverted_index_by_using_hashtable;

public class HashEntries <Key, Value>{
	
	private Key a;
	private Value b;
	private Boolean deleted;
	
	public HashEntries(Key a, Value b) 
	{
		this.a=a;
		this.b=b;
		deleted=false;
	}
	
	public void setterDeleted(Boolean flag) 
	{
		deleted=flag;
	}
	public Boolean getterDeleted() 
	{
		return deleted;
	}
	
	
	public Key getterKey() {return a;}
	public Value getterVal() {return b;}
	public void setterValue(Value V) {b=V;};
}
