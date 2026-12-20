package Coding.optimize;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final int capacity;
	
	public LRUCache(int capacity) {
		super(capacity, 0.75f, true);
		this.capacity = capacity;
	}
	
	@Override
	protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
		return size() > capacity;
	}

	public static void main(String[] args) {
		
		LRUCache<Integer, String> cache = new LRUCache<Integer, String>(4);
		
		cache.put(1, "Kafka");
		cache.put(2, "Angular");
		cache.put(3, "Java");
		cache.put(4, "Spring Boot");
		cache.put(5, "Microservices");
		cache.put(6, "SQL");
		
		cache.get(5);
		
		cache.put(6, "Rest API");
		
		System.out.println(cache);
	}
}

