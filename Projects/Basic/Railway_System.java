/* 3. Railway Reservation System Create a railway ticket booking application.

Requirements:

Display available train classes.
Accept passenger age and journey distance.
Calculate ticket fares.
Check seat availability.
Book and cancel tickets.
Apply senior citizen discounts.
Display booking details.  */

import java.util.Scanner;

class Railway_System {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String Dest1 = Mumbai, Dest2 = Bangalore, Dest3 = Delhi, Dest4 = Dehradun;
        char ch = ' ';
        do {
            System.out.println("\n\t\t!!! WELCOME TO RAILWAY RESERVATION SYSTEM !!!");
            System.out.print("\nENTER (START / STOP) TO OPERATE SYSTEM: ");
            String Operations = sc.next();

            if ("start".equalsIgnoreCase(Operations)) {
                System.out.println("\n|| HEY START BOOKING YOU TICKETS ||");
                System.out.print("ENTER YOUR DESTINATION: ");
                String Destination = sc.next();

                System.out.println("\nAVAILABLE TRAINS: " + "\n\n1. Vande Bharat Express" + "\n2. Rajdhani Express"
                        + "\n3. Chennai Express" + "\n4. Telangana SF Express");
                System.out.print("\nSELECT TRAIN ACCOURDING TO YOU DESTINATION: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1: {
                        System.out.println("\nSELECTED TRAIN: Vande Bharat Express");
                        System.out.println("\nSELECT TRAIN CLASSES");
                        System.out.println("1. 1st AC" + "\n2. 2nd AC" + "\n3. SLEEPER");
                        System.out.print("\nENTER CLASS CHOICE: ");
                        int classChoice = sc.nextInt();
                        switch (classChoice) {
                            case 1: {
                                System.out.println("SELECTED: 1st Ac");
                                
                                break;
                            }
                            case 2: {
                                System.out.println("SELECTED: 2st Ac");
                                break;
                            }
                            case 3: {
                                System.out.println("SELECTED: SLEEPER");
                                break;
                            }

                            default: {
                                System.out.println("INVALID CLASS");
                            }
                        }

                        System.out.print("\nENTER NUMBER OF PASSENGERS: ");
                        break;
                    }
                    case 2: {
                        System.out.println("\nSELECTED TRAIN: Rajdhani Express");
                        break;
                    }
                    case 3: {
                        System.out.println("\nSELECTED TRAIN: Chennai Express");
                        break;
                    }
                    case 4: {
                        System.out.println("\nSELECTED TRAIN: Telangana SF Express");
                        break;
                    }
                    default: {
                        System.out.println("INVALID OPERATIONS");
                    }
                }

            } else if ("stop".equalsIgnoreCase(Operations)) {
                System.out.println("\t\t|| THANKYOU FOR VISITING ||");
            } else
                System.out.println("INVALID OPERATIONS");
            System.out.print("\nDO YOU WANT TO CONTINUE BOOKING SEATS ENTER (Y / N): ");
            ch = sc.next().charAt(0);
        } while (ch == 'y' || ch == 'Y');
        System.out.println("\n\t|| THANKYOU FOR BOOKING TICKITS ||");
        System.out.println("|| THANKYOU ||");
    }
}