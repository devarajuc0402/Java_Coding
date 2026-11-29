package Thread;

public class RaceCondition {

    int count = 0;
    
    public static void main(String[] args) {
		
    	RaceCondition rc = new RaceCondition();
    	rc.increment();
    	int res = rc.incrementDisplay();
    	System.out.println(res);
	}

    void increment() {

        count++;
    }
    
    int incrementDisplay() {

        return count;
    }
}
