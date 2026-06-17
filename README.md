# DClassic Books

Aplikasi Android untuk menjelajahi koleksi buku klasik. Menampilkan daftar buku, detail buku, dan informasi toko buku.

## Screenshots

| Home | Books | Book Detail |
|------|-------|-------------|
| ![Home](screenshots/image%204.png) | ![Books](screenshots/image%206.png) | ![Book Detail](screenshots/image%2010.png) |

## Fitur

- Login screen
- Home dengan carousel
- Daftar buku dengan RecyclerView
- Detail buku
- Informasi toko buku

## Persyaratan

- **Android Studio** Meerkat Feature Drop 2024.3.2 Patch 1 — [Download](https://developer.android.com/studio)
- **Android SDK** API level 35
- **Java 11** (sudah termasuk dalam Android Studio)
- Perangkat/emulator Android minimal Android 8.0 (Oreo)

## Cara Clone dan Install

### 1. Clone Repository

Buka terminal / Command Prompt, lalu jalankan:

```bash
git clone https://github.com/NvmberMan/dclassic-books.git
```

### 2. Buka di Android Studio

1. Buka **Android Studio**
2. Klik **Open** (bukan New Project)
3. Pilih folder `dclassic-books` yang baru di-clone
4. Tunggu hingga proses **Gradle sync** selesai (bisa beberapa menit pertama kali)

### 3. Setup Android SDK

Jika muncul error SDK tidak ditemukan:

1. Di Android Studio, buka **File → Project Structure → SDK Location**
2. Pastikan **Android SDK Location** sudah terisi (biasanya otomatis terdeteksi)
3. Klik **OK**

### 4. Jalankan Aplikasi

**Menggunakan Emulator:**
1. Buka **Device Manager** (ikon HP di toolbar kanan)
2. Klik **Create Virtual Device**
3. Pilih perangkat (contoh: Pixel 6) → klik Next
4. Pilih system image API 26 atau lebih tinggi → Download jika belum ada → klik Next → Finish
5. Klik tombol ▶ **Run** (Shift+F10)

**Menggunakan HP Android:**
1. Aktifkan **Developer Options** di HP:
   - Masuk ke **Pengaturan → Tentang Ponsel**
   - Ketuk **Nomor Build** sebanyak 7 kali hingga muncul "Anda sekarang adalah developer"
2. Aktifkan **USB Debugging** di **Pengaturan → Opsi Pengembang**
3. Hubungkan HP ke laptop via USB
4. Izinkan koneksi jika ada popup di HP
5. Pilih perangkat kamu di dropdown di Android Studio
6. Klik tombol ▶ **Run** (Shift+F10)

## Troubleshooting

**Gradle sync gagal / error JDK:**
- Buka **File → Settings → Build, Execution, Deployment → Build Tools → Gradle**
- Set **Gradle JDK** ke `JAVA_HOME` atau versi JDK yang tersedia
- Klik **OK** lalu sync ulang (**File → Sync Project with Gradle Files**)

**SDK tidak ditemukan:**
- Pastikan Android Studio sudah terinstall lengkap dengan Android SDK
- Buka **SDK Manager** (ikon di toolbar) dan install API 26+

**Build error setelah clone:**
- Coba **Build → Clean Project**, lalu **Build → Rebuild Project**

## Teknologi

- **Bahasa:** Java
- **Min SDK:** 26 (Android 8.0 Oreo)
- **Target SDK:** 36
- **Libraries:** AppCompat, Material Design, Design, RecyclerView, ViewPager2
