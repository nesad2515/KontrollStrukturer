package ifAndSwitchOppgaver;

import static javax.swing.JOptionPane.*;

public class oppgave1 {
    public static void main(String[] args) {
        String age = showInputDialog("Hva er din alder?");
        int ageInt = Integer.parseInt(age);

        if (ageInt >= 20) {
            System.out.println("Du er myndig nok og kan kjøp alkohol som er over 22%");
        }
        else if (ageInt >= 18){
            System.out.println("Du er myndig men kan ikke kjøpe alkohol med mer enn 22 % på polet");
        }
        else if (ageInt < 18) {
            System.out.println("Du er for ung til å kjøpe på polet");
        }

    }
}
