package sgab.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author maffort <maffort@gmail.com>
 */
public class PasswordDigest {

    public static String passwordDigestMD5(String passwd) {

        try {
            // OBSERVAÇÃO (code review): Uso de MD5 não é recomendado para hash de senhas.
            // MD5 é considerado fraco e vulnerável a colisões. Sugestão: utilizar
            // PBKDF2, BCrypt ou Argon2 que são algoritmos projetados para hashing de
            // senhas (incluem sal, e permitem parametrização de custo).
            // Benefícios: maior resistência a ataques de força bruta e rainbow tables.
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(passwd.getBytes("UTF8"));

            byte s[] = md.digest();
            String result = "";
            // Code smell: concatenação de String em loop -> usa StringBuilder para
            // eficiência
            for (int i = 0; i < s.length; i++)
                result += Integer.toHexString((0x000000ff & s[i]) | 0xffffff00).substring(6);

            return result;
        } catch (NoSuchAlgorithmException | UnsupportedEncodingException ex) {
            // Boas práticas: não envolver exceções checked em RuntimeException genérica sem
            // contexto.
            // Preferir lançar uma exceção customizada ou retornar Optional/um resultado
            // falho para
            // possibilitar tratamento adequado nas camadas superiores.
            throw new RuntimeException(ex);
        }
    }
}
