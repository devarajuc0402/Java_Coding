package Thread;

public class RaceConditionSolution {

    int count = 0;
    
    public static void main(String[] args) {
		
    	RaceCondition rc = new RaceCondition();
    	rc.increment();
    	int res = rc.incrementDisplay();
    	System.out.println(res);
	}

    synchronized void increment() {

        count++;
    }
    
    int incrementDisplay() {

        return count;
    }
}

