
// Le programme demande deux nombres à l'utilisateur.
// Il demande l'opérateur souhaité (+, -, *, /, %).
// Il affiche le résultat.
// Il demande : "Voulez-vous recommencer ? (O/N)".
// Si 'O', ça repart.
// Si 'N', le programme s'arrête avec un message "Au revoir".

import java.util.InputMismatchException;
import java.util.Scanner;

public class Programme {

    public static void main(String[] args) {
        int result = 0;
        String fini = ("");
        String signe = ("");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entré un premier chiffre");
        int firstNumber = scanner.nextInt();

        scanner.nextLine();
        System.out.println("entrer l'opérateur souhaité exemple +,-,*,/,%");
        String operateur = scanner.nextLine();

        while (!operateur.equals("+") && !operateur.equals("-") && !operateur.equals("*") && !operateur.equals("/")
                && !operateur.equals("%")) {
            System.out.println("l'operateur entrer n'est pas reconnu, entrer l'opérateur souhaité exemple +,-,*,/,%");
            operateur = scanner.nextLine();
        }
        System.out.println("Entré un deuxième chiffre");
        int secondNumber = scanner.nextInt();
        while (secondNumber == 0 && operateur.equals("/")) {
            System.out.println("division par 0 impossible, entrer un nouveau chiffre");
            secondNumber = scanner.nextInt();
        }
        if (operateur.equals("+")) {
            result = firstNumber + secondNumber;
            System.out.println("le resulta est : " + result);
        }
        if (operateur.equals("-")) {
            result = firstNumber - secondNumber;
            System.out.println("le resulta est : " + result);
        }
        if (operateur.equals("/")) {
            result = firstNumber / secondNumber;
            System.out.println("le resulta est : " + result);
        }
        if (operateur.equals("%")) {
            result = firstNumber % secondNumber;
            System.out.println("le resulta est : " + result);
            System.out.println("Voulez-vous recommencer ? (O/N)");
            fini = scanner.nextLine();
        }
        // c'est ici que ca marche pas
        while (fini.equals("O")) {
            main(args);
            if (fini.equals("N")) {
                break;
            }

        }
        scanner.close();
    }

}