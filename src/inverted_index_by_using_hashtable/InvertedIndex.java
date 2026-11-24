package inverted_index_by_using_hashtable;
import java.util.Scanner;

public class InvertedIndex 
{	
	Boolean usingPaf;
	int capacity;
	double loadFactor;
	Boolean usingDH;
	AdtHashTable<String, AdtHashTable<String,Integer>> outerTable;
	
	
	public InvertedIndex(String usingpaf, String usingdh, int capacity, double loadFactor) {

		this.capacity=capacity;
		this.loadFactor=loadFactor;
		
		if(usingpaf.equals("PAF")) 
		{
			usingPaf=true;
		}
		else if (usingpaf.equals("SSF")) 
		{
			usingPaf=false;
		}
		
		if(usingdh.equals("DH")) 
		{
			usingDH=true;
		}
		else 
		{
			usingDH=false;
		}
		
		
		if(usingdh.equals("DH")) {
		
		outerTable= new DoubleHashingHash(capacity,loadFactor,usingPaf);
		
		}
		
		else if(usingdh.equals("LP"))
		{
			outerTable= new LinearProbingHash(capacity,loadFactor,usingPaf);
		}
		
	}
	
	
	public void add(String word, String documentName) 
	{
		
		word=word.toLowerCase();
		
		AdtHashTable<String,Integer> val=outerTable.get(word);
		
		if(val==null) 
		{
			
			if(usingDH) 
			{
				DoubleHashingHash<String, Integer> innerTable=new DoubleHashingHash(11,loadFactor, usingPaf);
				innerTable.put(documentName, 1);
				outerTable.put(word, innerTable);
			}
			else 
			{

				LinearProbingHash<String, Integer> innerTable=new LinearProbingHash(11,loadFactor, usingPaf);
				innerTable.put(documentName, 1);
				
				outerTable.put(word, innerTable);
			}
			
			
		}
		
		else 
		{
			Integer innerVal=val.get(documentName);
			if(innerVal==null) 
			{
				val.put(documentName, 1);
			}
			else 
			{
				val.put(documentName, innerVal+1);
			}
		}
		
	}
	
    public AdtHashTable<String, Integer> remove(String word) 
    {
        if (word == null) 
        {
            return null;
        }
        return outerTable.remove(word.toLowerCase());
    }
	
	
	public AdtHashTable<String , Integer> search(String word)
	{
		word=word.toLowerCase();
		AdtHashTable<String , Integer> val= outerTable.get(word);
		if(val==null) 
		{
			return null;
		}
		else{return val;}
				
	}
	
	public int getCollisionCount() 	
		{
		
		return outerTable.getCollisionCount();
		}
	

	
	
	public void printSearchResult(AdtHashTable<String , Integer> val) 
	{
	    
	   
	    if (val == null || val.isEmpty()) 
	    {
	        System.out.println("Not found!");
	        return;
	    }
	    System.out.println(val.size() + " documents found");
	    
	    
	    
	    AbstractHash<String, Integer> table = (AbstractHash<String, Integer>) val;
	    
	    for (int i = 0; i < table.entries.length; i++) 
	    {
	        if (table.entries[i] != null && !table.entries[i].getterDeleted()) 
	        {
	            System.out.println(table.entries[i].getterVal() + "-" + table.entries[i].getterKey());
	        }
	
	    }
	
	

	}


	
	}
