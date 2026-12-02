package com.miaww.payment;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends Activity {
    LinearLayout root, historyBox;
    EditText amountInput, noteInput;
    Spinner methodSpinner;
    TextView statusText;
    int navy = Color.rgb(16,24,39), teal = Color.rgb(20,184,166);
    String[] methods = {"Transfer bank (manual)", "QRIS (belum aktif)", "DANA (belum aktif)", "OVO (belum aktif)", "GoPay (belum aktif)"};

    int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density); }
    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD); return t;
    }
    GradientDrawableBox dummy;
    void addSpace(LinearLayout box, int h) { View v = new View(this); box.addView(v, new LinearLayout.LayoutParams(1, dp(h))); }
    android.graphics.drawable.GradientDrawable bg(int color, int radius) {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    LinearLayout card() {
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(16),dp(16),dp(16),dp(16)); c.setBackground(bg(Color.WHITE,18));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=dp(14); root.addView(c,p); return c;
    }
    void label(LinearLayout c, String s) { TextView t=text(s,13,Color.rgb(95,105,120),true); c.addView(t); addSpace(c,7); }
    void heading(LinearLayout c, String s) { c.addView(text(s,20,navy,true)); }
    Button button(String s) {
        Button b = new Button(this); b.setText(s); b.setTextColor(Color.WHITE); b.setAllCaps(false);
        b.setBackground(bg(teal,14)); return b;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18),dp(22),dp(18),dp(24)); root.setBackground(Color.rgb(244,247,250));
        scroll.addView(root); setContentView(scroll);
        LinearLayout hero = new LinearLayout(this); hero.setOrientation(LinearLayout.VERTICAL); hero.setPadding(dp(20),dp(22),dp(20),dp(22)); hero.setBackground(bg(navy,22));
        root.addView(hero, new LinearLayout.LayoutParams(-1,-2));
        hero.addView(text("miaww.",30,Color.WHITE,true));
        addSpace(hero,6); hero.addView(text("PEMBAYARAN MUDAH DAN PRAKTIS",11,Color.rgb(205,215,228),true));
        addSpace(root,18);
        LinearLayout form = card(); heading(form,"Buat pembayaran");
        addSpace(form,14); label(form,"Nominal pembayaran (Rp)");
        amountInput = new EditText(this); amountInput.setSingleLine(true); amountInput.setHint("Contoh: 50000");
        amountInput.setInputType(InputType.TYPE_CLASS_NUMBER); amountInput.setPadding(dp(12),dp(12),dp(12),dp(12)); amountInput.setBackground(bg(Color.rgb(243,246,249),12)); form.addView(amountInput);
        addSpace(form,12); label(form,"Keterangan (opsional)");
        noteInput = new EditText(this); noteInput.setSingleLine(true); noteInput.setHint("Nama produk atau jasa");
        noteInput.setPadding(dp(12),dp(12),dp(12),dp(12)); noteInput.setBackground(bg(Color.rgb(243,246,249),12)); form.addView(noteInput);
        addSpace(form,12); label(form,"Metode pembayaran");
        methodSpinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, methods);
        methodSpinner.setAdapter(adapter); form.addView(methodSpinner);
        addSpace(form,14);
        Button pay = button("Lanjutkan pembayaran"); form.addView(pay, new LinearLayout.LayoutParams(-1,dp(52)));
        pay.setOnClickListener(v -> createPayment());
        LinearLayout info = card(); heading(info,"Informasi");
        addSpace(info,8); info.addView(text("Versi demo MIAWW. Pembayaran belum diproses secara online. Transfer harus diverifikasi langsung oleh pemilik rekening. QRIS dan e-wallet akan aktif setelah payment gateway resmi terhubung.",13,Color.DKGRAY,false));
        LinearLayout hist = card(); heading(hist,"Riwayat di sesi ini");
        addSpace(hist,8); statusText=text("Belum ada transaksi.",13,Color.GRAY,false); hist.addView(statusText);
        addSpace(root,4);
        root.addView(text("MIAWW • SIMPLE PAYMENT",11,Color.GRAY,true));
    }
    void createPayment() {
        String amount = amountInput.getText().toString().trim();
        if (amount.isEmpty() || amount.equals("0")) { amountInput.setError("Masukkan nominal pembayaran"); return; }
        String method = (String)methodSpinner.getSelectedItem();
        if (!method.startsWith("Transfer")) {
            new AlertDialog.Builder(this).setTitle("Metode belum aktif")
                .setMessage("Metode ini akan tersedia setelah MIAWW terhubung ke penyedia pembayaran resmi. Silakan pilih transfer bank untuk demo.")
                .setPositiveButton("Mengerti",null).show(); return;
        }
        String note = noteInput.getText().toString().trim();
        String formatted;
        try { formatted = NumberFormat.getNumberInstance(new Locale("id","ID")).format(Long.parseLong(amount)); }
        catch(Exception e) { formatted=amount; }
        new AlertDialog.Builder(this).setTitle("Permintaan pembayaran dibuat")
            .setMessage("Nominal: Rp " + formatted + "\nMetode: Transfer bank\nKeterangan: " + (note.isEmpty() ? "-" : note) +
            "\n\nIni hanya simulasi. Detail rekening dan konfirmasi pembayaran harus disediakan oleh admin. Jangan anggap pembayaran berhasil sebelum dana benar-benar masuk.")
            .setPositiveButton("OK",(d,w)->{
                statusText.setText("Permintaan terakhir: Rp " + formatted + " • Menunggu verifikasi (demo)");
            }).show();
    }
    static class GradientDrawableBox {}
}
