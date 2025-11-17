package PasswordGenerator;

import java.security.SecureRandom;

public class Randomizer {

    public String generatePassword(){
  
        String characterPool = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";

        SecureRandom ran = new SecureRandom();
        StringBuilder sb = new StringBuilder();
            for(int x = 0 ; x <= 16; x++){
                int getIndex = ran.nextInt(characterPool.length());
                char getValue = characterPool.charAt(getIndex);

                sb.append(getValue);

            }
            String password = sb.toString();
            
            return password;
    }

}
