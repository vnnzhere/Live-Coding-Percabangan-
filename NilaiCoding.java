import java.util.Scanner;

public class NilaiCoding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hasilCoding = "", nilaiInterview, hasilInterview = "";
        int nilaiCoding;

       System.out.print("Nilai Coding     :");
        nilaiCoding = sc.nextInt();
        sc.nextLine();
        System.out.print("Nilai Interview  :");
        nilaiInterview = sc.next();

        if (nilaiCoding > 80 && nilaiCoding <= 100){
            hasilCoding = "LOLOS";
        }
        else if (nilaiCoding >= 60 && nilaiCoding <= 80){
            hasilCoding = "DIPERTIMBANGKAN";
        }
        else if (nilaiCoding < 60){
            hasilCoding = "GAGAL";
        }
        if (nilaiInterview.equalsIgnoreCase("A") || nilaiInterview.equalsIgnoreCase("B")){
            hasilInterview = "LOLOS";
        }
        else {
            hasilInterview = "GAGAL";
        }
        if ((hasilCoding.equals("LOLOS") || hasilCoding.equals("DIPERTIMBANGKAN"))
            && hasilInterview.equals("LOLOS")){
            System.out.print("Selamat Kamu Berhasil Menjadi Calon Programmer");
        }
        else {
            System.out.println("Maaf Kamu Belum Berhasil Menjadi Calon Programmer");
        }
        sc.close();
    }
}