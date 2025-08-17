package br.com.sprojeto.jogoforca.model;

import br.com.sprojeto.jogoforca.exception.GameIsFinishedException;
import br.com.sprojeto.jogoforca.exception.LetterAlreadyInputtedException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static br.com.sprojeto.jogoforca.model.ForcaJogoStatus.LOSE;
import static br.com.sprojeto.jogoforca.model.ForcaJogoStatus.PENDING;
import static br.com.sprojeto.jogoforca.model.ForcaJogoStatus.WIN;

public class ForcaJogo {
    private final static int FORCA_INITIAL_LINE_LENGTH = 9;
    private final static int FORCA_INITIAL_LINE_LENGTH_WITH_LINE_SEPARATOR = 10;

    private final int lineSize;
    private final int forcaInitialSize;
    private final List<ForcaChar> forcaPaths;
    private final List<ForcaChar> characters;
    private final List<Character> failAttempts = new ArrayList<>();

    private String forca;
    private ForcaJogoStatus forcaJogoStatus;

    public ForcaJogo(final List<ForcaChar> characters) {
        var whiteSpaces = " ".repeat(characters.size());
        var characterSpace = "-".repeat(characters.size());
        this.lineSize = FORCA_INITIAL_LINE_LENGTH_WITH_LINE_SEPARATOR + whiteSpaces.length();
        this.forcaJogoStatus = PENDING;
        this.forcaPaths = buildForcaPathsPositions();
        buildForcaDesign(whiteSpaces, characterSpace);
        this.characters = setCharacterSpacesPositionInGame(characters, whiteSpaces.length());
        this.forcaInitialSize = forca.length();
    }

    public ForcaJogoStatus getForcaJogoStatus() {
        return forcaJogoStatus;
    }

    public void inputCharacter(final char character){
        if (this.forcaJogoStatus != PENDING){
            var message = this.forcaJogoStatus == WIN ?
                    "Parabéns você ganhou!" :
                    "Você perdeu, tente novamente";
            throw new GameIsFinishedException(message);
        }

        var found = this.characters.stream()
                .filter(c -> c.getCharacter() == character)
                .toList();

        if (this.failAttempts.contains(character)){
            throw new LetterAlreadyInputtedException("A letra '"+ character + "' já foi informada anteriormente");
        }

        if (found.isEmpty()){
            failAttempts.add(character);
            if (failAttempts.size() >= 6){
                this.forcaJogoStatus = LOSE;
            }
            rebuildForca(this.forcaPaths.removeFirst());
            return;
        }

        if (found.getFirst().isVisible()){
            throw new LetterAlreadyInputtedException("A letra '"+ character + "' já foi informada anteriormente");
        }

        this.characters.forEach(c -> {
            if (c.getCharacter() == found.getFirst().getCharacter()){
                c.enableVisibility();
            }
        });
        if (this.characters.stream().noneMatch(ForcaChar::isInvisible)){
            this.forcaJogoStatus = WIN;
        }
        rebuildForca(found.toArray(ForcaChar[]::new));
    }

    @Override
    public String toString() {
        return this.forca;
    }

    private List<ForcaChar> buildForcaPathsPositions(){
        final var HEAD_LINE = 3;
        final var BODY_LINE = 4;
        final var LEGS_LINE = 5;
        return new ArrayList<>(
                List.of(
                        new ForcaChar('O', this.lineSize * HEAD_LINE + 6),
                        new ForcaChar('|', this.lineSize * BODY_LINE + 6),
                        new ForcaChar('/', this.lineSize * BODY_LINE + 5),
                        new ForcaChar('\\', this.lineSize * BODY_LINE + 7),
                        new ForcaChar('/', this.lineSize * LEGS_LINE + 5),
                        new ForcaChar('\\', this.lineSize * LEGS_LINE + 7)
                )
        );
    }

    private List<ForcaChar> setCharacterSpacesPositionInGame(final List<ForcaChar> characters, final int whiteSpacesAmount){
        final  var LINE_LETTER = 6;
        for (int i = 0; i < characters.size(); i++) {
            characters.get(i).setPosition(this.lineSize * LINE_LETTER + FORCA_INITIAL_LINE_LENGTH + i);
        }
        return characters;
    }

    private void rebuildForca(final ForcaChar... forcaChars){
        var forcaBuilder = new StringBuilder(this.forca);
        Stream.of(forcaChars).forEach(
                h -> forcaBuilder.setCharAt(h.getPosition(), h.getCharacter()
                ));
        var failMessage = this.failAttempts.isEmpty() ? "" : "Tentativas" + this.failAttempts;
        this.forca = forcaBuilder.substring(0, forcaInitialSize) + failMessage;
    }

    private void buildForcaDesign(final String whiteSpaces, final String characterSpaces){
        this.forca = "  -----  " + whiteSpaces + System.lineSeparator() +
                "  |   |  " + whiteSpaces + System.lineSeparator() +
                "  |   |  " + whiteSpaces + System.lineSeparator() +
                "  |      " + whiteSpaces + System.lineSeparator() +
                "  |      " + whiteSpaces + System.lineSeparator() +
                "  |      " + whiteSpaces + System.lineSeparator() +
                "  |      " + whiteSpaces + System.lineSeparator() +
                "=========" + characterSpaces + System.lineSeparator();
    }

}