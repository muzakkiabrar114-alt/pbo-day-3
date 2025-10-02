public class App {
    public static void main(String[] args) throws Exception {
       Mahasiswa mhs = new Mahasiswa("Zakki", "Informatika", "123",3.5);
       mhs.tampilData();

      Pegawai pegawai = new Pegawai("Abrar","2323", "MataKuliah");
       pegawai.tampilData();
       pegawai.mengajar();
       pegawai.istirahat();
      
    //    Akun akun = new Akun(username:"user1", password:"pass123")
    //    System.out.println("login dengan password 'pass123':"+ akun.login(inputPassword:"pass123"));
    //    System.out.println("login dengan password 'wrongpass':"+ akun.login(inputPassword:"wrongpass"));
    //    Akun.gantiPassword(oldPass:"pass123", newpass:"newpass456");
    //    System.out.println("login dengan password 'newpass456':"+ akun.login(inputPassword:"newpass456"));

    }
}
