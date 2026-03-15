package PemlanModul1Bab2;

public class Student {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private double average;
    private static int count;
    public Student () {
        name = "";
        address = "";
        age = 0;
        count++;
    }
    public Student (String n, String a, int ag) {
        name = n;
        address = a;
        age = ag;
        count++;
    }
    public Student (double c,double d, double e) {
        mathGrade = c;
        englishGrade = d;
        scienceGrade = e;
        count++;
    }
    public static void jumlahObjek () {
        System.out.println("Banyaknya Objek yang dibuat adalah: " + count);
    }
    public void setName (String n) {
        name = n;
    }
    public void setAddress (String a) {
        address = a;
    }
    public void setAge (int ag) {
        age = ag;
    }
    public void setMath (double math) {
        mathGrade = math;
    }
    public void setEnglish (double english) {
        englishGrade = english;
    }
    public void setScience (double science) {
        scienceGrade = science;
    }
    private double getAverage () {
        double result = 0;
        result = (mathGrade+scienceGrade+englishGrade) / 3;
        return result;
    }
    public void displayMessage () {
        System.out.println("Siswa dengan nama "+name);
        System.out.println("Beralamat di "+address);
        System.out.println("Berumur "+age);
        System.out.println("mempunyai nilai rata rata "+getAverage());
        statusAkhir();
        jumlahObjek();
    }

    //jawaban no 3
    public boolean statusAkhir () {
        double average = getAverage();
        if (average >= 61) {
            System.out.println("Lolos");
            return true;
        } else {
            System.out.println("Remidi");
            return false;
        }

    }
}
