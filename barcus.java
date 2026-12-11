import java.util.Scanner;
public class barcus {
    public static void main(String[] args) {
        Scanner llegir = new Scanner(System.in);
        String[][] mx = {{" ","A","B","C","D","E"},{"1","*","*","*","*","*"},{"2","*","*","*","*","*"},{"3","*","*","*","*","*"},{"4","*","*","*","*","*"},{"5","*","*","*","*","*"}};
        int xVaixellAC = (int)(Math.random()*5+1);
        int yVaixellA = (int)(Math.random()*5+1);
        int xVaixellB = (int)(Math.random()*5+1);
        int yVaixellB = (int)(Math.random()*5+1);
        boolean guanyatA = false;
        boolean guanyatB = false;
        String posInput;
        int counter = 0;

        System.out.println("Benvingut a Enfonsar el Vaixell, selecciona les coordenades");

        while (guanyatA !=true && guanyatB !=true){
            for(int i = 0; i<mx.length;i++){
                for(int j = 0;j<mx[i].length;j++)
                    System.out.print(mx[i][j]);
                System.out.print("\n");
            }
            posInput = llegir.nextLine();
            String[] splitedPos = posInput.split("");


            if (splitedPos.length==2){
                int xpos = -1;
                int ypos = Integer.parseInt(splitedPos[1]);
                switch (splitedPos[0]) {
                    case "a":
                        xpos = 1;
                        break;
                    case "b":
                        xpos = 2;
                        break;
                    case "c":
                        xpos = 3;
                        break;
                    case "d":
                        xpos = 4;
                        break;
                    default:
                        System.out.print("Posició Invalida");
                        break;
                    
                }
                if(xVaixellA == xpos && yVaixellA == ypos){
                    System.out.println("Tocat i Enfonsat");
                    mx[xVaixellA][yVaixellA] = "x";
                    for(int i = 0; i<mx.length;i++){
                        for(int j = 0;j<mx[i].length;j++)
                            System.out.print(mx[i][j]);
                        System.out.print("\n");
                    }
                    mx[xVaixellA][yVaixellA] = "*";
                    guanyatA = true;
                } else if (xVaixellB == xpos && yVaixellB == ypos){
                    System.out.printf("Tocat i Enfonsat");
                    mx[xVaixellB][yVaixellB] = "x";
                    for(int i = 0; i<mx.length;i++){
                        for(int j = 0;j<mx[i].length;j++)
                            System.out.print(mx[i][j]);
                        System.out.print("\n");
                    }
                    mx[xVaixellB][yVaixellB] = "*";
                    guanyatB = true;
                } else{
                    System.out.println("Aigua");
                    mx[xpos][ypos] = "V";
                    for(int i = 0; i<mx.length;i++){
                        for(int j = 0;j<mx[i].length;j++)
                            System.out.print(mx[i][j]);
                        System.out.print("\n");
                    }
                    mx[xpos][ypos] = "*";
                    counter++;
                }
            } else{
                System.out.println("Falten dades");
                continue;
            }
        }
        System.out.print("Has guanyat");
        mx[xVaixellA][yVaixellA] = "x";
        mx[xVaixellB][yVaixellB] = "x";

        for(int i = 0; i<mx.length;i++){
                for(int j = 0;j<mx[i].length;j++)
                    System.out.print(mx[i][j]);
                System.out.print("\n");
        }
        llegir.close();
    }
}

