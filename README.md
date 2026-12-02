# MIAWW Android – starter project

Ini adalah **prototipe/demo Android**, bukan aplikasi pembayaran produksi dan belum berupa APK siap pasang.

## Isi prototipe
- Beranda MIAWW dengan desain modern.
- Input nominal dan keterangan.
- Pilihan transfer bank dan tampilan opsi QRIS/e-wallet yang belum aktif.
- Simulasi permintaan pembayaran.
- Label yang menjelaskan bahwa pembayaran belum diproses atau diverifikasi otomatis.

## Cara membuka
1. Ekstrak ZIP.
2. Buka folder `MIAWW_Android_Project` melalui Android Studio.
3. Gunakan JDK 17 dan Android SDK 35.
4. Tunggu Gradle Sync, lalu jalankan di emulator/perangkat Android.

## Sebelum menerima uang sungguhan
- Daftarkan usaha/merchant ke penyedia pembayaran resmi.
- Integrasikan API payment gateway di backend server.
- Simpan secret key hanya di backend, jangan di aplikasi Android.
- Verifikasi status pembayaran melalui callback/webhook resmi.
- Buat autentikasi admin dan database transaksi yang aman.

Jangan gunakan bukti transfer gambar sebagai satu-satunya verifikasi pembayaran. Jangan meminta PIN, password, atau OTP pelanggan.
