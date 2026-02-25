import java.io.*;

public class CryptoExchange {
	public static void main(String args[]) throws Exception {
		// inizio main
		InputStreamReader keyIS;
		BufferedReader keyBR;
		int i = 0;
		String scelta;

		keyIS = new InputStreamReader(System.in);
		keyBR = new BufferedReader(keyIS);

		while (i != 1000) {// inizio while
			System.out.println("Cosa vuoi fare?");
			System.out.println("1, Registrazione");
			System.out.println("2, Accesso");
			System.out.println("1000, Per uscire");

			System.out.print("Inserisci scelta: ");
			scelta = keyBR.readLine();

			try {// inizio try-catch
				i = Integer.parseInt(scelta);
			} catch (NumberFormatException e) {
				i = 999;
			} // fine try-catch

			switch (i) {
			case 1: {
				System.out.println("Registrazione");
				break;
			}
			case 2: {
				System.out.println("Accesso");
				break;
			}
			case 1000: {
				System.out.println("Uscita");
				break;
			}
			default: {
				System.out.println("Scelta non presente");
				break;
			}
			} // fine switch
		} // fine while

	} // fine main
} // fine EsempioMenu
