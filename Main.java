public class Main {
    public static void main(String[] args) {

        StudentRegistration reg = new StudentRegistration();

        try {
            // 1. Uji sukses
            reg.register("Budi", 20);

            // 2. Uji nama kosong
            reg.register("", 25);

            // 3. Uji umur di bawah 16
            reg.register("Andi", 15);

        } catch (InvalidNameException e) {
            System.out.println("Error Nama: " + e.getMessage());

        } catch (InvalidAgeException e) {
            System.out.println("Error Umur: " + e.getMessage());
        }
    }
}
