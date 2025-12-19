import java.util.*;

public class ascii{
    static String[][] s = {
        
        { " XX  XXX  XXXX XXX  XXXX XXXX XXXX X  X XXXX XXXX X  X X    X  X X  X  XX  XXXX  XX  XXXX XXXX XXXX X  X X  X X  X X  X X  X XXXX "},
        { "X  X X  X X  X X  X X    X    X  X X  X  X     X  X X  X    X XX XX X X  X X  X X  X X  X X      X  X  X X  X X  X X  X X  X   X  "},
        { "XXXX XXXX X    X  X XXXX XXXX X    XXXX  X     X  XX   X    X  X X XX X  X XXXX X  X XXXX XXXX   X  X  X X  X X  X  XX   XXX  X   "},
        { "X  X X  X X  X X  X X    X    X XX X  X  X   X X  X X  X    X  X X XX X  X X    X  X X X     X   X  X  X X  X X XX X  X    X X    "},
        { "X  X XXX  XXXX XXX  XXXX X    XX X X  X XXXX  XX  X  X XXXX X  X X  X  XX  X     XX  X  X XXXX   X  XXXX  XX  X  X X  X    X XXXX "}
    };

    
    static String[][] numbers = {
        { " XXXX   X  XXXX XXXX X  X XXXX XXXX XXXX XXXX XXXX " },
        { " X  X  XX  X  X    X X  X X    X       X X  X X  X " },
        { " X  X   X    X  XXXX XXXX XXX  XXXX   X  XXXX XXXX   " },
        { " X  X   X   X      X    X    X X  X  X   X  X    X  " },
        { " XXXX XXXX XXXX XXXX    X XXXX XXXX  X   XXXX XXXX " }
    };

    
    static String[][] signs = {
        { "     XX   XXX  XX   XXX  XX   " },
        { "     X  X   X X  X   X X  X  " },
        { "     XX  XX  X  X   X XX    " },
        { "     X  X   X  X   X X  X   " },
        { "     XX  XXX  XX   XXX  XX   " }
    };

    public static void main(String[] args){
        showASCIIMenu();
    }

    static void showASCIIMenu(){
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true){
            System.out.println("==== ASCII PROJECT ====");
            System.out.println("1. Letter");
            System.out.println("2. Word");
            System.out.println("3. Sentence");
            System.out.println("4. Message");
            System.out.println("5. Range");
            System.out.println("6. Numbers");
            System.out.println("7. Signs");
            System.out.print("Enter your choice-- ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice){
                case 1: Letter(sc); break;
                case 2: Word(sc); break;
                case 3: Sentence(sc); break;
                case 4: Message(sc); break;
                case 5: Range(sc); break;
                case 6: Numbers(sc); break;
                case 7: Signs(sc); break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 7");
            }

            System.out.print("\nDo you want to continue? (Press 1 for Yes, any other number to exit): ");
            int repeat = sc.nextInt();
            if (repeat != 1) {
                System.out.println("Thank you! Program ended.");
                break;
            }
            sc.nextLine(); 
        }
        sc.close();
    }

    static void Letter(Scanner sn) {
        System.out.println("Letter ASCII --");
        char c [];
        System.out.print("Enter a Letter: ");
        String s1 = sn.nextLine();
        int p = Character.toUpperCase(s1.charAt(0))-64;
        int cnt = 5 * (p-1);
        for(int i=0;i<5;i++){
            c = String.valueOf(s[i][0]).toCharArray();
            for(int j=cnt;j<cnt+5;j++){
                System.out.print(c[j]);
            }
            System.out.println();
        }
    }

    static void Word(Scanner sn) {
        System.out.println("Word ASCII --");
        char c[];
        System.out.print("Enter a Word: ");
        String s1 = sn.nextLine();
        for(int i=0;i<5;i++){
            for(int k=0; k<s1.length();k++){
                int p=Character.toUpperCase(s1.charAt(k))-64;
                int cnt=5*(p-1);
                c=String.valueOf(s[i][0]).toCharArray();
                for(int j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Sentence(Scanner sn) {
        System.out.println("Sentence ASCII --");
        char c[];
        System.out.print("Enter a Sentence: ");
        String s1 = sn.nextLine();
        for(int i=0;i<5;i++){
            for(int k=0; k<s1.length();k++){
                char ch = s1.charAt(k);
                if(ch == ' '){
                    System.out.print("     ");
                    continue;
                }
                int p=Character.toUpperCase(ch)-64;
                int cnt=5*(p-1);
                c=String.valueOf(s[i][0]).toCharArray();
                for(int j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Message(Scanner sn) {
        System.out.println("Message ASCII --");
        System.out.println("Enter your Message (type STOP on a new line to finish):");

        List<String> lines = new ArrayList<>();
        while(true){
            String input = sn.nextLine();
            if(input.equalsIgnoreCase("STOP")) break;
            lines.add(input);
        }

        for(String s1 : lines){
            for(int i=0;i<5;i++){
                for(int k=0; k<s1.length();k++){
                    char ch = s1.charAt(k);
                    if(ch == ' '){
                        System.out.print("     ");
                        continue;
                    }
                    int p=Character.toUpperCase(ch)-64;
                    int cnt=5*(p-1);
                    char c[]=String.valueOf(s[i][0]).toCharArray();
                    for(int j=cnt;j<cnt+5;j++){
                        System.out.print(c[j]);
                    }
                }
                System.out.println();
            }
        }
    }

    static void Range(Scanner sn) {
        System.out.println("Range ASCII --");
        System.out.print("Enter starting alphabet: ");
        char start = Character.toUpperCase(sn.nextLine().charAt(0));
        System.out.print("Enter ending alphabet: ");
        char end = Character.toUpperCase(sn.nextLine().charAt(0));

        for(int i=0;i<5;i++){
            for(char ch = start; ch <= end; ch++){
                int p = ch - 64;
                int cnt = 5 * (p - 1);
                char[] c = s[i][0].toCharArray();
                for(int j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Numbers(Scanner sn){
        System.out.println("Numbers ASCII --");
        System.out.print("Enter numbers: ");
        String s1 = sn.nextLine();
        char c[];
        for(int i=0;i<5;i++){
            for(int k=0;k<s1.length();k++){
                int p = s1.charAt(k) - '0';  // 0-9
                int cnt = 5 * p;
                c = String.valueOf(numbers[i][0]).toCharArray();
                for(int j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }

    static void Signs(Scanner sn){
        System.out.println("Signs ASCII --");
        System.out.print("Enter signs (#,@,%,&,$,!): ");
        String s1 = sn.nextLine();
        char c[];
        for(int i=0;i<5;i++){
            for(int k=0;k<s1.length();k++){
                int p=0;
                switch(s1.charAt(k)){
                    case '#': p=0; break;
                    case '@': p=1; break;
                    case '%': p=2; break;
                    case '&': p=3; break;
                    case '$': p=4; break;
                    case '!': p=5; break;
                    default: p=-1; break;
                }
                if(p==-1){
                    System.out.print("     "); // space for unknown sign
                    continue;
                }
                int cnt = 5 * p;
                c = String.valueOf(signs[i][0]).toCharArray();
                for(int j=cnt;j<cnt+5;j++){
                    System.out.print(c[j]);
                }
            }
            System.out.println();
        }
    }
}
