    package PemlanModul1Bab2;
    import java.util.Scanner;

    public class MainStudent {
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);

            //jawaban no 4
            System.out.print("Masukkan jumlah siswa yang ingin diiinput : ");
            int jumlah = input.nextInt();
            input.nextLine();

            Student[] daftarSiswa = new Student[jumlah];

            for (int i = 0; i < jumlah; i++) {
                System.out.println("\n-- input siswa ke - " + (i+1) + "--");
                System.out.print("Nama : ");
                String nama = input.nextLine();
                System.out.print("Alamat : ");
                String alamat = input.nextLine();
                System.out.print("Umur : ");
                int umur = input.nextInt();

                daftarSiswa[i] = new Student(nama, alamat, umur);

                System.out.print("Nilai Math: ");
                daftarSiswa[i].setMath(input.nextInt());
                System.out.print("Nilai Science: ");
                daftarSiswa[i].setScience(input.nextInt());
                System.out.print("Nilai English: ");
                daftarSiswa[i].setEnglish(input.nextInt());
                input.nextLine();

            }

                System.out.println("====== Data seluruh Siswa ======");
                for (int i = 0; i < daftarSiswa.length; i++) {
                    daftarSiswa[i].displayMessage();
                    System.out.println("--------------------------------");
                }


            Student anna = new Student();
            anna.setName("Anna");
            anna.setAddress("Malang");
            anna.setAge(20);
            anna.setMath(100);
            anna.setScience(89);
            anna.setEnglish(80);
            anna.displayMessage();

            //Menggunakan constructor lain
            System.out.println("===================");
            Student chris = new Student("Chris", "Malang", 21);
            chris.setMath(70);
            chris.setScience(60);
            chris.setEnglish(100);
            chris.displayMessage();

            //siswa dengan nama anna dirubah informasi alamat dan umurnya melalui constructor
            System.out.println("===================");
            anna = new Student("anna", "Batu", 18);
            anna.displayMessage();

            //siswa dengan nama chris dirubahinformasi alamat dan umurnya melalui method
            System.out.println("===================");
            chris.setAddress("Surabaya");
            chris.setAge(22);
            chris.displayMessage();

            //jawaban no 3
            System.out.println("===================");
            Student john = new Student(50, 30, 80);
            john.setName("John");
            john.setAddress("Solo");
            john.setAge(20);
            john.displayMessage();


        }
        
    }
