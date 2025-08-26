    
    import java.util.Random;
    import java.util.Scanner;
    public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int hemligt_tal = rand.nextInt(10);

System.out.println("Du ska gissa på ett tal mellan 1-10 du har 3 forsok"); 


for(int i = 0; i<3; i++){
System.out.println("Gissa ett tal 1 -10");
    int gissning = input.nextInt();
    if(gissning == hemligt_tal){
        System.out.println("Grattis du har rätt");
        break;
    }
    if(i == 2){ 
        System.out.println("Tyvärr lyckades du inte. Talet var " + hemligt_tal);
    }
 
    else if(gissning < hemligt_tal){
        System.out.println("För lågt lite högre");
    }
    else{
        System.out.println("För högt lite lägre");
    }
}


    }
}
