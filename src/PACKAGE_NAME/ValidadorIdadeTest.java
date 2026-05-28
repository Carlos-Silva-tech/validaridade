package PACKAGE_NAME;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadorIdadeTest {
            ValidadorIdade validadorIdade = new ValidadorIdade();
            @Test
            void menorDeIdade() {
                int idade = 17;
                boolean resultado = validadorIdade.MaiorDeIdade(idade);

                assertEquals(false, resultado, "17 deveria ser menor de idade");
            }
                @Test
                void igualDezoito() {
                    int idade = 18;
                    boolean resultado = validadorIdade.MaiorDeIdade(idade);
                    assertTrue(resultado,"18 deveria ser maior de idade");
            }
                    @Test
                    void maiorDezoito() {
                        assertTrue(validadorIdade.MaiorDeIdade (19), "19deveria ser maior de idade");





            }
        }
