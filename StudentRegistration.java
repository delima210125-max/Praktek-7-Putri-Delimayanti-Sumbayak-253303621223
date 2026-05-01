public class StudentRegistration {

    public void register(String nama, int umur) 
            throws InvalidNameException, InvalidAgeException {

        // Validasi nama kosong
        if (nama.isEmpty()) {
            // THROW: Nama kosong tidak diperbolehkan → sistem meledak
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // Validasi umur
        if (umur < 16 || umur > 60) {
            // THROW: Umur di luar batas → sistem meledak
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Jika lolos semua validasi
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}
