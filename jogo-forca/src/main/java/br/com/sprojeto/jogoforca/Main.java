package br.com.sprojeto.jogoforca;

import br.com.sprojeto.jogoforca.exception.GameIsFinishedException;
import br.com.sprojeto.jogoforca.exception.LetterAlreadyInputtedException;
import br.com.sprojeto.jogoforca.model.ForcaChar;
import br.com.sprojeto.jogoforca.model.ForcaJogo;

import java.util.Scanner;
import java.util.stream.Stream;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String... args) {
        var characters = Stream.of(args)
                .map(a -> a.toLowerCase().charAt(0))
                .map(ForcaChar::new).toList();
        System.out.println(characters);
        var forcaJogo = new ForcaJogo(characters);
        System.out.println("Bem vindo ao jogo da forca, tente adivinhar a palavra, boa sorte");
        System.out.println(forcaJogo);
        var option = -1;
        while (true){
            System.out.println("Selecione uma das opções:");
            System.out.println("1 - Informar uma letra");
            System.out.println("2 - Verificar status do jogo");
            System.out.println("3 - Sair do jogo");
            option = scanner.nextInt();
            switch (option){
                case 1 -> inputCharacter(forcaJogo);
                case 2 -> showGameStatus(forcaJogo);
                case 3 -> System.exit(0);
                default -> System.out.println("Opção inválida");
            }

        }
    }

    private static void showGameStatus(final ForcaJogo forcaJogo) {
        System.out.println(forcaJogo.getForcaJogoStatus());
        System.out.println(forcaJogo);
    }

    private static void inputCharacter(final ForcaJogo forcaJogo) {
        System.out.println("Informe uma letra");
        var character = scanner.next().charAt(0);
        try {
            forcaJogo.inputCharacter(character);
        } catch (LetterAlreadyInputtedException ex) {
            System.out.println(ex.getMessage());
        } catch (GameIsFinishedException ex) {
            System.out.println(ex.getMessage());
            System.exit(0);
        }
        System.out.println(forcaJogo);
    }

}
