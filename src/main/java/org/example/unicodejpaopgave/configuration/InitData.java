package org.example.unicodejpaopgave.configuration;

import lombok.RequiredArgsConstructor;
import org.example.unicodejpaopgave.Repository.UnicodeRepository;
import org.example.unicodejpaopgave.model.Unicode;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class InitData implements CommandLineRunner {
    private final UnicodeRepository repo;

    @Override
    public void run(String... args) throws Exception {

        Set<Character> charList = new HashSet<>();

        for (int i = 0; i < Character.MAX_VALUE; i++) {
            charList.add((char)i);
        }

        for (Character character : charList) {
            Unicode unicode = new Unicode();


            unicode.setUnicode((int)character);
            unicode.setLetter(character);

            if (character.equals('R')) {
                unicode.setDescription("My favorite");
            }
            else {
                unicode.setDescription("Not my favorite");
            }

            repo.save(unicode);
        }
    }
}
