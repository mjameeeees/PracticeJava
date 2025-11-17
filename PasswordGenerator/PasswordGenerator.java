package PasswordGenerator;
public class PasswordGenerator {
    public static void main(String[] args) {
        Randomizer ran = new Randomizer();
        System.out.println(ran.generatePassword());
    }
}