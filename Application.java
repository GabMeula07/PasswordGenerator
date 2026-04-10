import generator.PasswordGenerator;
import generator.PasswordGeneratorConfig;

import java.util.Scanner;
public class Application {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int lenght;

        System.out.print("Digite o tamanho da senha desejada: ");
        lenght = scanner.nextInt();

        PasswordGeneratorConfig config = new PasswordGeneratorConfig(
            lenght, true, true, true, true);
        PasswordGenerator passwordGenerator = new PasswordGenerator(config); 

        System.out.println("Senha gerada: ");
        System.out.println(passwordGenerator.generate());

        scanner.close();
    }
}
