import java.io.*;
import java.util.*;

abstract class MenuItem {

    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    public abstract void tampilMenu();
}

class Makanan extends MenuItem {

    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println(getNama() + " - Rp" + getHarga() + " | " + jenisMakanan);
    }
}

class Minuman extends MenuItem {

    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println(getNama() + " - Rp" + getHarga() + " | " + jenisMinuman);
    }
}

class DaftarMenu {

    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenu() {
        System.out.println("\n===== DAFTAR MENU =====");

        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getItem(int index) throws Exception {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new Exception("Menu tidak ditemukan");
        }

        return daftarMenu.get(index);
    }

    public void simpanKeFile() throws IOException {

        BufferedWriter writer =
            new BufferedWriter(
                new FileWriter("menu.txt")
            );

        for (MenuItem item : daftarMenu) {

            writer.write(
                item.getNama()
                + ","
                + item.getHarga()
                + ","
                + item.getKategori()
            );

            writer.newLine();
        }

        writer.close();
    }
}

class Pesanan {

    private ArrayList<MenuItem> daftarPesanan =
        new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }

    public void tampilStruk()
        throws IOException {

        double subtotal = 0;
        double promoMinuman = 0;
        double diskon = 0;

        for (MenuItem item : daftarPesanan) {
            subtotal += item.getHarga();
        }

        if (subtotal > 50000) {

            for (MenuItem item : daftarPesanan) {

                if (item instanceof Minuman) {
                    promoMinuman = item.getHarga();
                    break;
                }
            }
        }

        double totalSetelahPromo =
            subtotal - promoMinuman;

        if (totalSetelahPromo > 100000) {
            diskon =
                totalSetelahPromo * 10 / 100;
        }

        double total =
            totalSetelahPromo - diskon;

        BufferedWriter writer =
            new BufferedWriter(
                new FileWriter("struk.txt")
            );

        System.out.println(
            "\n===== STRUK PEMBAYARAN ====="
        );

        writer.write(
            "===== STRUK PEMBAYARAN ====="
        );

        writer.newLine();

        for (MenuItem item : daftarPesanan) {

            System.out.println(
                item.getNama()
                + " - Rp"
                + item.getHarga()
            );

            writer.write(
                item.getNama()
                + " - Rp"
                + item.getHarga()
            );

            writer.newLine();
        }

        System.out.println(
            "--------------------------"
        );

        System.out.println(
            "Subtotal        : Rp"
            + subtotal
        );

        System.out.println(
            "Promo Minuman   : Rp"
            + promoMinuman
        );

        System.out.println(
            "Diskon 10%      : Rp"
            + diskon
        );

        System.out.println(
            "Total Bayar     : Rp"
            + total
        );

        writer.write(
            "Subtotal : Rp" + subtotal
        );

        writer.newLine();

        writer.write(
            "Promo Minuman : Rp"
            + promoMinuman
        );

        writer.newLine();

        writer.write(
            "Diskon : Rp"
            + diskon
        );

        writer.newLine();

        writer.write(
            "Total Bayar : Rp"
            + total
        );

        writer.close();
    }
}

public class tugas3_wisnu {

    public static void main(String[] args) {

        Scanner input =
            new Scanner(System.in);

        DaftarMenu menu =
            new DaftarMenu();

        Pesanan pesanan =
            new Pesanan();

        menu.tambahMenu(
            new Makanan(
                "Nasi Goreng",
                25000,
                "Makanan Berat"
            )
        );

        menu.tambahMenu(
            new Makanan(
                "Ayam Bakar",
                30000,
                "Makanan Berat"
            )
        );

        menu.tambahMenu(
            new Minuman(
                "Es Teh",
                10000,
                "Dingin"
            )
        );

        menu.tambahMenu(
            new Minuman(
                "Jus Jeruk",
                15000,
                "Segar"
            )
        );

        int pilih;

        do {

            System.out.println(
                "\n=== MANAJEMEN RESTORAN ==="
            );

            System.out.println(
                "1. Tambah Menu"
            );

            System.out.println(
                "2. Tampilkan Menu"
            );

            System.out.println(
                "3. Pesan Menu"
            );

            System.out.println(
                "4. Cetak Struk"
            );

            System.out.println(
                "5. Simpan Menu ke File"
            );

            System.out.println(
                "6. Keluar"
            );

            System.out.print(
                "Pilih: "
            );

            pilih =
                input.nextInt();

            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print(
                        "Nama menu: "
                    );

                    String nama =
                        input.nextLine();

                    System.out.print(
                        "Harga: "
                    );

                    double harga =
                        input.nextDouble();

                    input.nextLine();

                    System.out.print(
                        "Kategori (Makanan/Minuman): "
                    );

                    String kategori =
                        input.nextLine();

                    if (
                        kategori.equalsIgnoreCase(
                            "Makanan"
                        )
                    ) {

                        menu.tambahMenu(
                            new Makanan(
                                nama,
                                harga,
                                "Custom"
                            )
                        );

                    } else {

                        menu.tambahMenu(
                            new Minuman(
                                nama,
                                harga,
                                "Custom"
                            )
                        );
                    }

                    System.out.println(
                        "Menu berhasil ditambahkan."
                    );

                    break;

                case 2:

                    menu.tampilkanMenu();

                    break;

                case 3:

                    int nomor;

                    do {

                        menu.tampilkanMenu();

                        System.out.print(
                            "\nNomor menu (0 = selesai): "
                        );

                        nomor =
                            input.nextInt();

                        if (nomor == 0) {
                            break;
                        }

                        try {

                            MenuItem item =
                                menu.getItem(
                                    nomor - 1
                                );

                            pesanan.tambahPesanan(
                                item
                            );

                            System.out.println(
                                item.getNama()
                                + " ditambahkan."
                            );

                        } catch (
                            Exception e
                        ) {

                            System.out.println(
                                e.getMessage()
                            );
                        }

                    } while (nomor != 0);

                    break;

                case 4:

                    try {

                        pesanan.tampilStruk();

                    } catch (
                        IOException e
                    ) {

                        System.out.println(
                            "Gagal membuat struk."
                        );
                    }

                    break;

                case 5:

                    try {

                        menu.simpanKeFile();

                        System.out.println(
                            "Menu berhasil disimpan."
                        );

                    } catch (
                        IOException e
                    ) {

                        System.out.println(
                            "Gagal menyimpan file."
                        );
                    }

                    break;

                case 6:

                    System.out.println(
                        "Terima kasih.Sudah memesan silahkan datang kembali"
                    );

                    break;

                default:

                    System.out.println(
                        "Pilihan tidak tersedia."
                    );
            }

        } while (pilih != 6);

        input.close();
    }
}