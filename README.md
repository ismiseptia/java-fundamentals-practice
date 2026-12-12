# Java Fundamentals Practice

Repository ini berisi kumpulan mini-aplikasi berbasis bahasa pemrograman **Java** sebagai dokumentasi pembelajaran pada mata kuliah **Pemrograman Dasar**, Program Studi Sistem Informasi, UIN Sunan Ampel Surabaya.

---

## 📂 Daftar Proyek

| No | Proyek | Direktori | Deskripsi Singkat |
| :- | :--- | :--- | :--- |
| 1 | **Game Tebak Angka (CLI)** | [`/01-tebak-angka-cli`](./01-tebak-angka-cli) | Permainan tebak angka acak (0–100) berbasis konsol dengan petunjuk *"terlalu kecil"* atau *"terlalu besar"*. |
| 2 | **Desktop Calculator (GUI)** | [`/02-calculator-gui`](./02-calculator-gui) | Kalkulator desktop menggunakan **Java Swing (`JFrame`)** dengan fitur aritmatika dasar, desimal, `Del`, dan `AC`. |

---

## 🔍 Detail & Konsep yang Diterapkan

### 1. Game Tebak Angka (CLI)
- **Lokasi:** `/01-tebak-angka-cli`
- **Konsep Utama:**
  - Pembangkitan angka acak (`Math.random()`).
  - Penanganan input pengguna melalui konsol (`Scanner`).
  - Perulangan kondisional (`while`) dan percabangan logika (`if-else`).

### 2. Desktop Calculator (Java Swing GUI)
- **Lokasi:** `/02-calculator-gui`
- **Konsep Utama:**
  - Perancangan antarmuka grafis menggunakan GUI Builder (Apache NetBeans) dan komponen `JFrame`.
  - *Event-Driven Programming* (`ActionPerformed`).
  - Struktur kontrol `switch-case`, manipulasi `String` (untuk fitur `Del`), serta konversi tipe data (`Double.parseDouble`).
- **Dokumentasi:** Laporan teknis lengkap dapat dilihat pada direktori [`/02-calculator-gui/docs`](./02-calculator-gui/docs).

---

## 🚀 Cara Menjalankan Proyek

1. Pastikan **JDK (Java Development Kit)** dan **Apache NetBeans IDE** sudah terpasang di perangkat Anda.
2. *Clone* repository ini melalui terminal atau Command Prompt:
   ```bash
   git clone [https://github.com/ismiseptia/java-fundamentals-practice.git](https://github.com/ismiseptia/java-fundamentals-practice.git)
3. Buka proyek atau file .java yang diinginkan melalui Apache NetBeans.
4. Klik kanan pada file utama, lalu pilih Run File (atau tekan Shift + F6).
