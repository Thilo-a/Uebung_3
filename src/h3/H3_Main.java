package h3;

public class H3_Main {

	public static void main(String[] args) {
		int max = 5;
		int fix = 2; 
		int wartend = 2;

		boolean istVoll = false; 
		
		if(fix >= max) {
			istVoll = true;
		}else {
			istVoll = false;
		}
		
		if (fix < max && wartend > 0) {
			int freiePlätze = max - fix; 
			if (wartend >= freiePlätze) {
				fix = max; 
				wartend -= freiePlätze;
				istVoll = true;
			}else {
				fix += wartend;
				wartend = 0;
			}
		}
		
		System.out.println("Max: " + max );
		System.out.println("fix: " + fix );
		System.out.println("wartend: " + wartend );
		System.out.println("istVoll: " + istVoll );
		
	}

}
