package IOHandlers;

import java.util.Scanner;

public class IOConsole implements IOHandler{
    @Override
    public String getName(){
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Please input your name. [Max: 5 characters]");
        String input = "";
        while (input.length()>5||input.isBlank()){
            input = keyboard.nextLine();
            if(input.length()>5){System.out.print("Invalid Input!. Please enter a name that is 5 characters or fewer.: ");}
            if(input.isBlank()){System.out.print("No Input. Please input your name: ");}
        }
        return input;
    }

    @Override
    public void outputString(String prompt) {
        System.out.println(prompt);
    }

    @Override
    public String getString(String prompt) {
        System.out.println(prompt);
        Scanner keyboard = new Scanner(System.in);
        return keyboard.nextLine();
    }

}
