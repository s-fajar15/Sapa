# Sapa — perubahan dari Monogram

Identitas
- Nama tampilan: Monogram -> Sapa (semua `strings.xml`, termasuk modul fitur)
- applicationId: `org.monogram` -> `app.sapa.chat` (debug: `app.sapa.chat.debug`)
- Nama APK dan artefak CI: `monogram-*` -> `sapa-*`
- Ikon launcher (adaptive + legacy webp), ikon monokrom, ikon notifikasi, splash, warna latar splash
- Paket Kotlin (`org.monogram.*`) sengaja TIDAK diubah, supaya tidak merusak kompilasi

Gaya
- `Color.kt`: palet Malam (gelap, aksen lime #D4FF3F) dan Langit (terang, gelembung keluar tinta)
- `Theme.kt`: bentuk komponen dengan satu sudut kiri-bawah lancip
- `Type.kt` + `res/font`: Inter (SIL OFL 1.1) dengan tracking rapat pada judul
- `AppearanceSettings.kt`: default tema Gelap dan warna dinamis mati (supaya palet Sapa terlihat)
- `AvatarShape.kt` / `PeerAvatar.kt`: avatar persegi membulat dengan sudut lancip
- `MessageBubbleChrome.kt`: radius 20dp, ekor gelembung 6dp
- `ChatRows.kt` + `ChatRowMetrics.kt`: baris obrolan jadi kartu; animasi tekan memantul (`PressScale.kt`)

Belum dikerjakan: dock navigasi kaca, judul besar "Pesan", header kaca di percakapan.
