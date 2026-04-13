import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        sc.nextLine(); 

        GymSystem gym = new GymSystem();

        for (int i = 0; i < n; i++) {
            String baris = sc.nextLine();
            String[] bagian = baris.split(" ");
            String perintah = bagian[0];

            if (perintah.equals("ADD")) {
                gym.addMember(bagian[1], bagian[2], bagian[3]);
            } else if (perintah.equals("TOPUP")) {
                gym.topUp(bagian[1], Integer.parseInt(bagian[2]));
            } else if (perintah.equals("BUY")) {
                gym.buy(bagian[1], bagian[2], Integer.parseInt(bagian[3]));
            } else if (perintah.equals("CHECK")) {
                gym.check(bagian[1]);
            } else if (perintah.equals("COUNT")) {
                System.out.println("Total member: " + gym.count());
            }
        }
        sc.close();
    }
}