package ifAndSwitchOppgaver;

//oppgave 2, 3 oppgave 4, må bruke else if alltid

import static javax.swing.JOptionPane.*;

public class oppgave2 {
    public static void main(String[] args) {
        String age = showInputDialog("Hva er din alder");
        int ageInt = Integer.parseInt(age);

        if(ageInt >= 70){
            System.out.println("Du er absolutt gammel nok for å kjøre bil, men må ha årlige legesjekker");
        }

        else if (ageInt >= 18){
            System.out.println("Du kan ta førerkort for bil og du trenger ikke årlige legesjekker ");
        }

        else {
                    System.out.println("Du er for ung til å kjøre opp til bil");
        }
        //if (ageInt < 18){
        //    System.out.println("Du er for ung til å kjøre opp til bil");
        //}
    }
}
