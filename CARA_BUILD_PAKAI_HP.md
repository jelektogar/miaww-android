# Cara membuat APK MIAWW hanya dengan HP Android

1. Download ZIP project ini.
2. Buka https://github.com/ di Chrome dan masuk/daftar akun.
3. Tekan tombol + lalu pilih New repository.
4. Isi nama repository `miaww-android`, pilih Public atau Private, lalu Create repository.
5. Di repository, pilih Add file > Upload files.
6. Ekstrak ZIP project di HP terlebih dahulu. Upload semua ISI folder hasil ekstrak, termasuk folder `.github`. Jika folder tersembunyi tidak terlihat, aktifkan tampilkan file tersembunyi di File Manager.
7. Commit changes ke branch `main`.
8. Buka tab Actions pada repository. Workflow `Build MIAWW APK` akan berjalan otomatis; jika belum, pilih workflow itu lalu tekan Run workflow.
9. Tunggu sampai workflow selesai dengan tanda hijau.
10. Buka hasil run, cari bagian Artifacts, lalu download `MIAWW-debug-APK`.
11. Ekstrak file artifact ZIP dan install `app-debug.apk` di HP. Jika diminta, izinkan instalasi aplikasi dari sumber tersebut.

Catatan:
- Perlu internet dan akun GitHub.
- Jika workflow tidak muncul, pastikan `.github/workflows/build-apk.yml` ikut ter-upload dan Actions diizinkan.
- Ini hanya APK debug/prototipe. QRIS/e-wallet dan pembayaran sungguhan belum aktif; integrasi payment gateway dan backend aman masih diperlukan.
- Jangan unggah secret key, PIN, password, atau OTP ke repository.
