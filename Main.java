import java.util.Random;

enum Simbolo {

    BANANA("🍌", 2),
    CEREJA("🍒", 5),
    ESTRELA("⭐", 10),
    DIAMANTE("💎", 50),
    SEVEN("7️⃣", 100);

    private String emoji;
    private int valor;

    Simbolo(String emoji, int valor) {
        this.emoji = emoji;
        this.valor = valor;
    }

    public String getEmoji() {
        return emoji;
    }

    public int getValor() {
        return valor;
    }

    public static Simbolo aleatorio() {
        Simbolo[] simbolos = values();
        Random random = new Random();
        return simbolos[random.nextInt(simbolos.length)];
    }
}

public class Main {

    public static void main(String[] args) {

        Simbolo s1 = Simbolo.aleatorio();
        Simbolo s2 = Simbolo.aleatorio();
        Simbolo s3 = Simbolo.aleatorio();

        System.out.println(" SLOT MACHINE ");
        System.out.println("-------------------");
        System.out.println(s1.getEmoji() + " | " + s2.getEmoji() + " | " + s3.getEmoji());
        System.out.println("-------------------");

        if (s1 == s2 && s2 == s3) {
            int premio = s1.getValor() * 10;
            System.out.println("JACKPOT! Você ganhou " + premio + " pontos!");
        } else if (s1 == s2 || s2 == s3 || s1 == s3) {
            int premio = s1.getValor() + s2.getValor() + s3.getValor();
            System.out.println("Dois iguais! Você ganhou " + premio + " pontos!");
        } else {
            System.out.println("Não foi dessa vez.");
        }
    }
}