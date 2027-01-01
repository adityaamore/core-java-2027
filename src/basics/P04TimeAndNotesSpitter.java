
/*P04_TimeAndNotesSplitter.java (/ aur % Modulo Mastery)

Part A: int totalSeconds = 5000; ko sirf / aur % use karke exact hours, minutes, aur seconds mein tod ke print kar (Expected: 1 hr 23 min 20 sec).

Part B: int amount = 2875; ke liye minimum ₹500, ₹200, ₹100, ₹50, ₹20, ₹5 ke kitne notes/coins lagenge — sirf / aur % se nikal.*/

public class P04TimeAndNotesSpitter {
    public static void main(String arg[]){

        System.out.println("Time");

        int totalSecond = 5000;

        int hour  = totalSecond /(3600);
        int remainsec = totalSecond % 3600;
        int min = remainsec / 60;
        int sec= remainsec % 60;

        System.out.println( hour+" hr "+min+" min "+sec+" sec ");

        int amount =2875;

        int first = 2875/500;
        int remain = 2875%500;
        int second = remain / 200;
        int remain2 = remain % 200;
        int third = remain2/100;
        int remain3= remain2%100;
        int fourth = remain3 /50;
        int remain4 =  remain3%50;
        int five = remain4/20;
        int remain5 = remain4%20;
        int six = remain5/5;
        int remain6= remain5%5;

        System.out.println("This are req notes:) for " +amount);
        System.out.println("This are req notes 500:)"+first);
        System.out.println("This are req notes 200:)"+second);
        System.out.println("This are req notes 100 :)"+third);
        System.out.println("This are req notes 50 :)"+fourth);
        System.out.println("This are req notes 20 :)"+five);
        System.out.println("This are req notes 5 :)"+six);
        System.out.println("This is remaining chillar <.!.>"+remain6);

    }

}
