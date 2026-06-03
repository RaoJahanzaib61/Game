import java.util.Random;
import java.util.Scanner;

    public class Ro_Pa_Sc_Game {
        public static void main(String[] args) {
            Random r = new Random();
            Scanner sc = new Scanner(System.in);
            int userPo = 0;
            int comPo = 0;
            System.out.println("The Choices are: \n 1- Scissor \n 2- Rock \n 3- Paper");
            int i = 1;
            System.out.println("This is Three Match Series");
            while (i <= 3) {
                System.out.println("Round = " + i);
                System.out.println("Your Points :" + userPo + "  Computer Points :" + comPo);
                System.out.print("Enter Your valid choice");
                int user = sc.nextInt();
                int com = r.nextInt(3) + 1;
                //System.out.println("Your choice=" + user + "Computer Cohice =" + com);
                switch (user) {
                    case 1 -> System.out.println("\"You Choose Scissor\"");
                    case 2 -> System.out.println("\"You Choose Rock\"");
                    case 3 -> System.out.println("\"You Choose Paper\"");
                    default -> System.out.println("Invalid Choice!");
                }
                switch (com) {
                    case 1 -> System.out.println("\"Com Choose Scissor\"");
                    case 2 -> System.out.println("\"Com Choose Rock\"");
                    case 3 -> System.out.println("\"Com Choose Paper\"");
                    default -> System.out.println("Com Invalid Choice!");
                }
                if (user > 3 || user < 1)
                    System.out.println("You Entered invalid choice!");
                else if (user == com) {
                    System.out.println("Match is Tie!");
                } else if ((user==2&&com==1)||(user==3&&com==2)||(user==1&&com==3)) {
                    System.out.println("You Win the Round" );
                    userPo++;
                } else if ((user==1&&com==2)||(user==2&&com==3)||(user==3&&com==1)) {
                    System.out.println("You lose the round");
                    comPo++;
                }
                else System.out.println("Server connection Problem");
                i++;
            }
            System.out.println("-----Game Results-----\n");
            System.out.println("Your Points: "+ userPo + "  Computer points: " + comPo);
            if (userPo>comPo)
                System.out.println("Congratulation! You won the series by :" + userPo+"/"+comPo
                );
            else if(userPo<comPo) System.out.println("Computer Won the series by :" + userPo+"/"+comPo);
            else System.out.println("Series is Tie");
            sc.close();
        }
    }


