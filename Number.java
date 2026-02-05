import java.util.*;
class Number{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    Random rd=new Random();
    int num=rd.nextInt(100)+1;
    int guess=0;
    int attempt=0;
    int maximumAttempts=4;
    System.out.println("Welcome5 Number Guessing Game!!");
    System.out.println(" Guess a Number Between 1 to 100 : ");

    while(guess != num && attempt <maximumAttempts){
      System.out.print("Enter Your Number : ");
      guess =sc.nextInt();
      attempt++;

      if(guess>num){
        System.out.println("Very High Number!!");
      }else if(guess<num){
        System.out.println("Low Number");
      }else{
        System.out.print("🎉🎉🎉🤷‍♀️Correct, You have Choose Correct Number. "+attempt+" Attempts");
      }
    }
    if(guess !=num){
        System.out.print("Game Over , The Correct Number was : "+num);
    }


  }
}