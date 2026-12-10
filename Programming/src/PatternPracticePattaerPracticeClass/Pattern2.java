package PatternPracticePattaerPracticeClass;

public class Pattern2 {
		  public static void main(String[] args) {
		    int num = 3;
		    int n = 1;
		    for(int i =1; i< num*2;i++){
		      for(int j =1; j<num*2;j++){
		        if(i+j<=num*2){
		          System.out.print((n++)+" ");
		        }
		        else { 
		        	System.out.print("  ");
		        }
		      }
		      n=1;
		      n+=i;
		      System.out.println();
		    }
		  }
		}

