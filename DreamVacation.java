import java.util.Scanner; 

 

public class DreamVacation { 

    public static void main(String[] args) { 

        Scanner keyboard = new Scanner(System.in); 

 

        String ready, budget, weather, place; 

 

        System.out.print("Are you ready to find your dream vacation? Type YES: "); 

        ready = keyboard.next(); 

 

        while (!ready.equals("YES")) { 

            System.out.println("Please type YES when you are ready."); 

            System.out.print("Are you ready? "); 

            ready = keyboard.next(); 

        } 

 

        System.out.print("What is your budget? low, medium, or high: "); 

        budget = keyboard.next(); 

 

        while (!budget.equals("low") && !budget.equals("medium") && !budget.equals("high")) { 

            System.out.println("Please type only low, medium, or high."); 

            System.out.print("What is your budget? "); 

            budget = keyboard.next(); 

        } 

 

        System.out.print("Do you like warm or cold weather? "); 

        weather = keyboard.next(); 

 

        while (!weather.equals("warm") && !weather.equals("cold")) { 

            System.out.println("Please type only warm or cold."); 

            System.out.print("Do you like warm or cold weather? "); 

            weather = keyboard.next(); 

        } 

 

        System.out.print("Do you prefer beach or mountains? "); 

        place = keyboard.next(); 

 

        while (!place.equals("beach") && !place.equals("mountains")) { 

            System.out.println("Please type only beach or mountains."); 

            System.out.print("Do you prefer beach or mountains? "); 

            place = keyboard.next(); 

        } 

 

        System.out.println(); 

        System.out.println("Your dream vacation is:"); 

 

        if (budget.equals("low")) { 

            if (weather.equals("warm") && place.equals("beach")) { 

                System.out.println("Mexico!"); 

            } 

            else { 

                System.out.println("Canada!"); 

            } 

        } 

        else if (budget.equals("medium")) { 

            if (weather.equals("warm") && place.equals("beach")) { 

                System.out.println("Spain!"); 

            } 

            else { 

                System.out.println("Switzerland!"); 

            } 

        } 

        else { 

            if (weather.equals("warm") && place.equals("beach")) { 

                System.out.println("Maldives!"); 

            } 

            else { 

                System.out.println("Norway!"); 

            } 

        } 

    } 

} 