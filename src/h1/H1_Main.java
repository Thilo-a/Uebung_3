package h1;

public class H1_Main {

	public static void main(String[] args) {
		double guthaben = -100; 
        double monEingang = 200;

        int rating = -2; 

        boolean warnhinweis = true;
        boolean negativ = false; 

        if(guthaben < 0 ) {
            negativ = true; 
        }else {
            negativ = true; 
        }

        if(guthaben > 0){
            rating += 3; 
        }

        if(guthaben == 0) {
            rating += 2; 
        }

        if(guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben) ){
            rating ++;
        }

        if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) ){
            rating --;
        }

        if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0  ){
            warnhinweis = true; 
        }else {
            warnhinweis = false; 
        }


        
        System.out.println("Rating: " + rating);
        System.out.println("Negativ: " + negativ);
        System.out.println("Warnhinweis: " + warnhinweis);
	}

}
