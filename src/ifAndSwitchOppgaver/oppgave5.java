package ifAndSwitchOppgaver;

import static javax.swing.JOptionPane.*;

public class oppgave5 {
    public static void main(String[] args) {
        String månde = showInputDialog("Hvilken månde er det: ");

        switch (månde) {
            case "Januar", "Februar", "Desember" -> {
                System.out.println("Dette er en Vinter månde");
            }
            case "Mars", "April", "Mai" -> {
                System.out.println("Dette er en Vår månde");
            }
            case "Juni", "Juli", "August" -> {
                System.out.println("Dette er en Sommer månde");
            }
            case "September", "Oktober", "November" -> {
                System.out.println("Dette er en Høst månde");
            }
        }
    }
}
