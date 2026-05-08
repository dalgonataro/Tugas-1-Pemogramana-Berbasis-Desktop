// untuk menerima input dari pelanggan
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //Membuat Array untuk Menu
        Menu[] daftarMenu = new Menu[8];

        //Makanan
        daftarMenu[0] = new Menu("Nila Bakar", 30_000, "Makanan");
        daftarMenu[1] = new Menu("Gurame Bakar", 35_000, "Makanan");
        daftarMenu[2] = new Menu("Ikan Mas Goreng", 32_000, "Makanan");
        daftarMenu[3] = new Menu("Sop Kepala Ikan Kakap", 37_000, "Makanan");

        //Minuman
        daftarMenu[4] = new Menu("Es Teh", 7_000, "Minuman");
        daftarMenu[5] = new Menu("Air Mineral", 5_000, "Minuman");
        daftarMenu[6] = new Menu("Jus Alpukat", 12_000, "Minuman");
        daftarMenu[7] = new Menu("Es Buah", 15_000, "Minuman");


        //Menampilkan Menu tanpa perulangan
        System.out.println(" ===== Daftar Menu ===== ");

        System.out.println(); //baris kosong
        System.out.println(" ~ Makanan ~ ");
        System.out.println(
                daftarMenu[0].NamaMenu + ": Rp" +
                        daftarMenu[0].Harga + " | " +
                        daftarMenu[0].Kategori
        );
        System.out.println(
                daftarMenu[1].NamaMenu + ": Rp" +
                        daftarMenu[1].Harga + " | " +
                        daftarMenu[1].Kategori
        );
        System.out.println(
                daftarMenu[2].NamaMenu + ": Rp" +
                        daftarMenu[2].Harga + " | " +
                        daftarMenu[2].Kategori
        );
        System.out.println(
                daftarMenu[3].NamaMenu + ": Rp" +
                        daftarMenu[3].Harga + " | " +
                        daftarMenu[3].Kategori
        );

        System.out.println(); //baris kosong
        System.out.println(" ~ Minuman ~ ");
        System.out.println(
                daftarMenu[4].NamaMenu + ": Rp" +
                        daftarMenu[4].Harga + " | " +
                        daftarMenu[4].Kategori
        );
        System.out.println(
                daftarMenu[5].NamaMenu + ": Rp" +
                        daftarMenu[5].Harga + " | " +
                        daftarMenu[5].Kategori
        );
        System.out.println(
                daftarMenu[6].NamaMenu + ": Rp" +
                        daftarMenu[6].Harga + " | " +
                        daftarMenu[6].Kategori
        );
        System.out.println(
                daftarMenu[7].NamaMenu + ": Rp" +
                        daftarMenu[7].Harga + " | " +
                        daftarMenu[7].Kategori
        );

        // membuat objek scanner
        Scanner input = new Scanner(System.in);
        // input pesanan makanan
        System.out.println("Masukkan makanan | Contoh: Nila Bakar = 2");
        String inputMakanan = input.nextLine();

        // Pecah input
        String[] bagianMakanan = inputMakanan.split("=");

        String makanan = bagianMakanan[0].trim();
        int jumlahMakanan = Integer.parseInt(
                bagianMakanan[1].trim()
        );

        int hargaMakanan = 0;

        if (makanan.equalsIgnoreCase("Nila Bakar")) {
            hargaMakanan = daftarMenu[0].Harga * jumlahMakanan;

        } else if (makanan.equalsIgnoreCase("Gurame Bakar")) {
            hargaMakanan = daftarMenu[1].Harga * jumlahMakanan;
        } else if (makanan.equalsIgnoreCase("Ikan Mas Goreng")) {
            hargaMakanan = daftarMenu[2].Harga * jumlahMakanan;
        } else if (makanan.equalsIgnoreCase("Sop Kepala Ikan Kakap")) {
            hargaMakanan = daftarMenu[3].Harga * jumlahMakanan;
        }


        //Input pesanan minuman
        System.out.println("Apakah ingin memesan minuman? (ya/tidak)");
        String jawab = input.nextLine();


        String minuman = "-";
        int hargaMinuman = 0;
        int jumlahMinuman = 0;

        if (jawab.equalsIgnoreCase("ya")) {

            System.out.println("Masukkan minuman:");
            String inputMinuman = input.nextLine();

            // Pecah input
            String[] bagianMinuman =
                    inputMinuman.split("=");

            minuman = bagianMinuman[0].trim();

            jumlahMinuman = Integer.parseInt(
                    bagianMinuman[1].trim()
            );

            if (minuman.equalsIgnoreCase("Es Teh")) {
                hargaMinuman = daftarMenu[4].Harga * jumlahMinuman;

            } else if (minuman.equalsIgnoreCase("Air Mineral")) {
                hargaMinuman = daftarMenu[5].Harga * jumlahMinuman;
            } else if (minuman.equalsIgnoreCase("Jus Alpukat")) {
                hargaMinuman = daftarMenu[6].Harga * jumlahMinuman;
            } else if (minuman.equalsIgnoreCase("Es Buah")) {
                hargaMinuman = daftarMenu[7].Harga * jumlahMinuman;
            }

        }

        //subTotal Pesanan
        int subTotal = hargaMakanan + hargaMinuman;

        String bonus = "-";

        //Bonus jika pembelian melebihi 50ribu
        if (subTotal > 50_000) {

            System.out.println("Selamat! Mendapatkan promo");

            System.out.println("Beli 1 Gratis 1 Minuman");

            System.out.println("Apakah anda ingin mengambil Promo ini? (iya/tidak)");
            String pilihBonus = input.nextLine();


            if (pilihBonus.equalsIgnoreCase("iya")) {

                // bonus mengikuti minuman yang dibeli
                if (minuman.equals("-")) {

                    bonus = "Bonus tidak tersedia karena tidak membeli minuman";

                } else if (minuman.equalsIgnoreCase("Es Teh")) {
                    bonus = "1 Es Teh Gratis";
                } else if (minuman.equalsIgnoreCase("Air Mineral")) {
                    bonus = "1 Air Mineral Gratis";
                } else if (minuman.equalsIgnoreCase("Jus Alpukat")) {
                    bonus = "1 Jus Alpukat Gratis";
                } else if (minuman.equalsIgnoreCase("Es Buah")) {
                    bonus = "1 Es Buah Gratis";
                }
            }

        }
            int diskon = 0;

            if (subTotal > 100_000) {

                diskon = subTotal * 10/100;
            }

        // Setelah diskon
        int setelahDiskon = subTotal - diskon;

            // Pajak 10%
            double pajak = subTotal * 0.10;

            // Biaya pelayanan
            int pelayanan = 20_000;

            // Total akhir
            double Total = setelahDiskon + pajak + pelayanan;

            //
            System.out.println("===== STRUK =====");
            System.out.println("Makanan : " + makanan + " x " + jumlahMakanan + " = Rp" + hargaMakanan);
            System.out.println("Minuman : " + minuman + " x " + jumlahMinuman + " = Rp" + hargaMinuman);
            System.out.println("Bonus : " + bonus);
            System.out.println("Diskon : Rp" + diskon);
            System.out.println("Pajak 10% : Rp" + pajak);
            System.out.println("Biaya Pelayanan : Rp" + pelayanan);
            System.out.println("Total   : Rp" + Total);

            input.close();
        }

    }




