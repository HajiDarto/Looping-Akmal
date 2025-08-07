public class loop {
    public static void main(String[] args) {
        int menabung = 0;
        for (int ayu = 0; ayu < 30; ayu++) {
            menabung += 1000;
            System.out.println("Menabung hari ke-" + (ayu + 1) + " = " + menabung);
        }
    }
}