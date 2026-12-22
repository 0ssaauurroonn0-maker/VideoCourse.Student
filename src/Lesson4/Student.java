package Lesson4;

public class Student {

    int id;
    String Name;
    int Year;
    double AveGradeMath;
    double AveGradeEcon;
    double AveGradeLang;
}
    class StudentTest{

        public static void main(String[] args){

            Student S1 = new Student();
            Student S2 = new Student();
            Student S3 = new Student();

            S1.id=1;
            S1.Name="Fedor";
            S1.Year=1925;
            S1.AveGradeEcon=3;
            S1.AveGradeMath=4;
            S1.AveGradeLang=2;

            S2.id=2;
            S2.Name="Petr";
            S2.Year=1926;
            S2.AveGradeEcon=4;
            S2.AveGradeMath=4;
            S2.AveGradeLang=5;

            S3.id=3;
            S3.Name="Dima";
            S3.Year=1927;
            S3.AveGradeEcon=5;
            S3.AveGradeMath=4;
            S3.AveGradeLang=2;

            System.out.println(S1.Name+": " + (S1.AveGradeEcon+S1.AveGradeMath+S1.AveGradeLang)/3);
            System.out.println(S2.Name+": " + (S2.AveGradeEcon+S2.AveGradeMath+S2.AveGradeLang)/3);
            System.out.println(S3.Name+": " + (S3.AveGradeEcon+S3.AveGradeMath+S3.AveGradeLang)/3);
        }

    }



