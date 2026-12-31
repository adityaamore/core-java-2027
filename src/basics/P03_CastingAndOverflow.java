

public class P03_CastingAndOverflow {
        public static void main (String arg []) {
            System.out.println("Implicit Conversion / wieding :");
            byte a = 10;
            short b = a;
            int c = b;
            long d = c;
            float e = d;
            double f = e;

            System.out.println(a);
            System.out.println(c);
            System.out.println(d);
            System.out.println(f);

           double one = 99.87;
           int co = (int) one;
           System.out.println("Narrowing:"+co) ;

           System.out.println("Char to ASCI and Back");
           char given = 'A';
           System.out.println("Int for char :"+ (int)given);

           int take = 66;
           System.out.println("Char for 66 :"+(char) take);

           int  mo = 7/2;
           double no =  (double) 7/2;

           System.out.println(mo);
           System.out.println(no);



           byte y = 127;
           y++ ;
           System.out.println(y);


           int max = Integer.MAX_VALUE;
           max = max+1;
           System.out.println(max);




}
}



