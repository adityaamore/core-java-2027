public class P05_IncrementTrap {
        public static void main (String arg []){
            int x = 5 ;
         int res1 = x++ + ++x ;
         int res2 = --x + x-- + ++x;

         System.out.println(res1);
         System.out.println(res2);
         System.out.println(x);

         int score = 100;
         score+=50;
         score-=30;
         score*=2;
         score/=4;
         score%=7;

         System.out.println(score);


        byte b =10;
     // byte b= b+5;
      b+=5;


        System.out.println(b);




        }
}


//res1 = 12  res 2 = 9   final x = 5 prdecited

          /*  Step-by-Step Dry Run (int x = 5;)
            Line 1: int res1 = x++ + ++x;

           1. x++ (Post): Pehle purani value use karo → 5. Turant x badh ke 6 ho gaya.

           2.  ++x (Pre): Pehle x ko badhao (6 → 7), phir nayi value use karo → 7.

           3.  Calculation: res1 = 5 + 7 = 12

           4.  Is line ke baad memory mein: res1 = 12, x = 7

           5 . Line 2: int res2 = --x + x--; (yahan x ki starting value 7 hai)

           6. --x (Pre): Pehle x ko ghatao (7 → 6), phir nayi value use karo → 6.

           7.   x-- (Post): Pehle current value use karo → 6. Turant x ghat ke 5 ho gaya.

           8.   Calculation: res2 = 6 + 6 = 12

           9 . Is line ke baad memory mein: res2 = 12, x = 5 */



