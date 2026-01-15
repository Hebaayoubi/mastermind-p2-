package mastermindoptimal;

import java.until.*;

public class mastermind {
	String rood="rood";
	String blauw="blauw";
	string groen="groen";
	string geel="geel";
	string paars="paars";
	string oranje="oranje ";
	
	string zwart="zwart";
	string wit="wit";
	string niks="niks";

	Arraylist resultRound1; 
	
	ArrayList secret; 
	
	Arraylist Ingevudewaarde; 
	
	public void generatieSecret() {
		secret[1,2,3,4]; 
	}
	
   int  beurt = 0;
	
 public void spelstarten() {
	 ronde();
 }
 public void ronde() { 
	 vraagstellen("dit is mijn vraag";
     System.out.println(Integer.toString(geheim[0]) + geheim[1] + geheim[2] + geheim[3]);

     for (teller = 0; teller <= 3; teller++)

     {

         System.out.println("voer een getal in");

         getal[teller] = input.nextInt();

     }
 }
 public void vraagstellen( string vraag ) {
    	 
	 scanner vraggstellen = new scanner(systeem.out.printnl);
	 vraagstellen.hasNext(vraag);
	 
 }
 public void rondespelen(){
    string antwoord1 =vraagstellen("dit is mijn vraag"); 
    string antwoord2 =vraagstellen("anders"); 
	 
 }
 public void  kleurenkiezen() {
	    String[] beschikbareKleuren = {"rood", "blauw", "groen", "geel", "paars", "oranje"};
	    String[] gekozenKleuren = new String[4];

	    System.out.println("Kies 4 kleuren uit: rood, blauw, groen, geel, paars, oranje");

	 
 }
 public void spelspelen() {
	    kleurenkiezen();

	    rondespelen();



	    System.out.println("Bedankt voor het spelen!");
	 
 }
 
 public int randomgetal() {
	   Random r = new Random();
	    return r.nextInt(6) + 1; 
	 
 }
 
} 


