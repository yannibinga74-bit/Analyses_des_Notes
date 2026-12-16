import java.util.Scanner;

public class Analyses_des_Notes {
    static double moyenne(double[] notes){
        double somme = 0;
        for (double n : notes) somme += n;
        return somme / notes.length;

    }
    static double max (double[] notes){
        double m = notes[0];
        for (double n : notes) if (n > m) m = n;
        return m;

    }

    static double min(double[] notes){
        double m = notes[0];
        for (double n : notes) if (n < m) m = n;
        return m;

    }

    static int nbNotesSousLaMoyenne(double[] notes){
        double moy = moyenne(notes);
        int count = 0;
        for (double n : notes) if (n < moy) count++;
        return count;

    }

    static String mention(double moy) {
        if (moy >= 16)
            return "Tres bien";
        else if (moy >= 14)
            return "Bien";
        else if (moy >= 12)
            return "Assez bien";
        else if (moy >= 10)
            return "passable";
        else
            return"Ajourne";

    }

    public static void main (String[] args ){
        Scanner sc = new Scanner(System.in);

        int nb;
        do {
            System.out.print("Nombre de notes : ");
            nb = sc.nextInt();
        }while(nb <= 0);

        double[] notes = new double[nb];

        for (int i = 0; i < nb; i++){
            do {
                System.out.print("Note " + (i + 1) + " : ");
                notes[i] = sc.nextDouble();
                if (notes[i] < 0 || notes[i] > 20){
                    System.out.println("Note invalide");
                }

            }while (notes[i] < 0 || notes[i] > 20);

        }
        double moy = moyenne(notes);
        System.out.println("\n==== BILAN: ====");
        System.out.printf("Moyenne : %.2f%n", moy);
        System.out.printf("Note max : %.2f%n", max(notes));
        System.out.printf("Note min : %.2f%n", min(notes));
        System.out.println("Notes sous la moyenne : " + nbNotesSousLaMoyenne(notes));
        System.out.println("Mention : " + mention(moy));

        sc.close();
    }
}
