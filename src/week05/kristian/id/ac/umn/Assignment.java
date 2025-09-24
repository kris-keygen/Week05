package week05.kristian.id.ac.umn;

import java.util.Scanner;

public class Assignment {
    static class Shape {
        private String color;

        public Shape() {}
        public Shape(String color) {
            this.color = color;
        }

        public void setColor(String color) { this.color = color; }
        public String getColor() { return color; }

        public double getArea() { return 0; }
        public double getPerimeter() { return 0; }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(double radius, String color) {
            super(color);
            this.radius = radius;
        }

        public double getRadius() { return radius; }
        public double getArea() { return Math.PI * radius * radius; }
        public double getPerimeter() { return 2 * Math.PI * radius; }
    }

    static class Square extends Shape {
        private double sisi;

        public Square(double sisi, String color) {
            super(color);
            this.sisi = sisi;
        }

        public double getSisi() { return sisi; }
        public double getArea() { return sisi * sisi; }
        public double getPerimeter() { return 4 * sisi; }
    }

    static class Rectangle extends Shape {
        private double panjang, lebar;

        public Rectangle(double panjang, double lebar, String color) {
            super(color);
            this.panjang = panjang;
            this.lebar = lebar;
        }

        public double getPanjang() { return panjang; }
        public double getLebar() { return lebar; }
        public double getArea() { return panjang * lebar; }
        public double getPerimeter() { return 2 * (panjang + lebar); }
    }

    static class Triangle extends Shape {
        private double alas, tinggi;

        public Triangle(double alas, double tinggi, String color) {
            super(color);
            this.alas = alas;
            this.tinggi = tinggi;
        }

        public double getAlas() { return alas; }
        public double getTinggi() { return tinggi; }

        public double getArea() { return 0.5 * alas * tinggi; }
        public double getPerimeter() {
            double miring = Math.sqrt(alas * alas + tinggi * tinggi);
            return alas + tinggi + miring;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("--------Program Menghitung Bangun Ruang-------");
            System.out.println("1. Lingkaran");
            System.out.println("2. Persegi");
            System.out.println("3. Persegi Panjang");
            System.out.println("4. Segitiga");
            System.out.println("5. Keluar");
            System.out.print("Pilihan : ");
            pilihan = s.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("-----------Lingkaran-----------");
                    System.out.print("Masukkan jari-jari : ");
                    double r = s.nextDouble();
                    System.out.print("Warna : ");
                    String c1 = s.next();
                    Circle lingkaran = new Circle(r, c1);
                    System.out.println("Warna : " + lingkaran.getColor());
                    System.out.println("Jari-jari : " + lingkaran.getRadius());
                    System.out.println("Keliling Lingkaran : " + lingkaran.getPerimeter());
                    System.out.println("Luas Lingkaran : " + lingkaran.getArea());
                    break;

                case 2:
                    System.out.println("-----------Persegi-----------");
                    System.out.print("Masukkan panjang sisi : ");
                    double sisi = s.nextDouble();
                    System.out.print("Warna : ");
                    String c2 = s.next();
                    Square persegi = new Square(sisi, c2);
                    System.out.println("Warna : " + persegi.getColor());
                    System.out.println("Panjang Sisi : " + persegi.getSisi());
                    System.out.println("Keliling Persegi : " + persegi.getPerimeter());
                    System.out.println("Luas Persegi : " + persegi.getArea());
                    break;

                case 3:
                    System.out.println("-----------Persegi Panjang-----------");
                    System.out.print("Masukkan panjang : ");
                    double p = s.nextDouble();
                    System.out.print("Masukkan lebar : ");
                    double l = s.nextDouble();
                    System.out.print("Warna : ");
                    String c3 = s.next();
                    Rectangle pp = new Rectangle(p, l, c3);
                    System.out.println("Warna : " + pp.getColor());
                    System.out.println("Panjang & Lebar : " + pp.getPanjang() + " & " + pp.getLebar());
                    System.out.println("Keliling Persegi Panjang : " + pp.getPerimeter());
                    System.out.println("Luas Persegi Panjang : " + pp.getArea());
                    break;

                case 4:
                    System.out.println("-----------Segitiga Siku-Siku-----------");
                    System.out.print("Masukkan alas : ");
                    double a = s.nextDouble();
                    System.out.print("Masukkan tinggi : ");
                    double t = s.nextDouble();
                    System.out.print("Warna : ");
                    String c4 = s.next();
                    Triangle segitiga = new Triangle(a, t, c4);
                    System.out.println("Warna : " + segitiga.getColor());
                    System.out.println("Alas & Tinggi : " + segitiga.getAlas() + " & " + segitiga.getTinggi());
                    System.out.println("Keliling Segitiga : " + segitiga.getPerimeter());
                    System.out.println("Luas Segitiga : " + segitiga.getArea());
                    break;

                case 5:
                    System.out.println("Keluar program...");
                    break;

                default:
                    System.out.println("Input tidak valid");
            }

        } while (pilihan != 5);

        s.close();
    }
}
