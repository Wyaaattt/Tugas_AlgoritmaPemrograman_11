
public class JumlahBilanganGenapGanjil {

    public static void main(String[] args) {
        int banyakGanjil = 0;
        int banyakGenap = 0;
        int jumlahGanjil = 0;
        int jumlahGenap = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                banyakGenap++;
                jumlahGenap += i;
            } else {
                banyakGanjil++;
                jumlahGanjil += i;
            }
        }

        System.out.println("Banyak bilangan ganjil: " + banyakGanjil);
        System.out.println("Banyak bilangan genap: " + banyakGenap);
        System.out.println("Jumlah bilangan ganjil: " + jumlahGanjil);
        System.out.println("Jumlah bilangan genap: " + jumlahGenap);
    }
}
