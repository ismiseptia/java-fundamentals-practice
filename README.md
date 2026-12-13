# Java Fundamentals Practice

Repository ini berisi kumpulan mini-aplikasi dan dokumentasi praktikum yang dibangun menggunakan bahasa pemrograman **Java** pada mata kuliah **Pemrograman Dasar** serta **Struktur Data** (Program Studi Sistem Informasi, UIN Sunan Ampel Surabaya).

## Daftar Proyek

### 1. Game Tebak Angka (CLI)
- **Folder:** [`/01-tebak-angka-cli`](./01-tebak-angka-cli)
- **Deskripsi:** Permainan interaktif berbasis konsol di mana sistem menghasilkan angka acak (0–100) dan pengguna harus menebaknya dengan petunjuk *"terlalu kecil"* atau *"terlalu besar"* hingga benar.
- **Konsep yang Diterapkan:** `Math.random()`, `Scanner` input handling, perulangan `while`, dan logika percabangan `if-else`.

### 2. Desktop Calculator (Java Swing GUI)
- **Folder:** [`/02-calculator-gui`](./02-calculator-gui)
- **Deskripsi:** Aplikasi kalkulator desktop berbasis antarmuka grafis menggunakan **Java Swing (`JFrame`)** yang mendukung operasi aritmatika dasar (`+`, `-`, `x`, `/`), bilangan desimal, hapus per karakter (`Del`), dan reset (`AC`).
- **Konsep yang Diterapkan:** GUI Builder (Apache NetBeans), *Event-Driven Programming* (`ActionPerformed`), struktur kontrol `switch-case`, manipulasi `String`, dan konversi tipe data (`Double.parseDouble`).
- **Dokumentasi:** Laporan teknis lengkap tersedia di [`/02-calculator-gui/docs`](./02-calculator-gui/docs).

### 3. Struktur Data & Algoritma (Laporan Praktikum)
- **Folder:** [`/03-data-structures`](./03-data-structures)
- **Deskripsi:** Dokumentasi dan implementasi konsep struktur data fundamental pada mata kuliah **Struktur Data**, mencakup **Sorting**, **Hash Table**, **Tree**, dan **Graph**.

## Cara Menjalankan Proyek
1. Pastikan **JDK (Java Development Kit)** dan **Apache NetBeans IDE** sudah terpasang di komputer.
2. Unduh atau *clone* repository ini:
   ```bash
   git clone https://github.com/ismiseptia/java-fundamentals-practice.git
   ```
3. Buka masing-masing file .java di NetBeans, lalu klik Run File (Shift + F6).
