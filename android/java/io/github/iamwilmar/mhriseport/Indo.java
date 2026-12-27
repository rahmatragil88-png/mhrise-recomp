package io.github.iamwilmar.mhriseport;

import java.util.HashMap;
import java.util.Map;

/** Indonesian strings, keyed by the English text. Missing entries stay English. */
final class Indo {
    private static final Map<String, String> M = new HashMap<>();
    static {
        M.put("FILE ACCESS", "AKSES FILE");
        M.put("Allow file access in Android settings, then return here to choose your game folder.", "Izinkan akses file di pengaturan Android, lalu kembali ke sini untuk memilih folder game.");
        M.put("Open permission settings", "Buka pengaturan izin");
        M.put("Allow access to all files, then return here.", "Izinkan akses ke semua file, lalu kembali ke sini.");
        M.put("Exit", "Keluar");
        M.put("GAME FILES", "FILE GAME");
        M.put("Choose the folder containing your extracted ExeFS and RomFS. MHRise reads the files in place.", "Pilih folder berisi ExeFS dan RomFS hasil ekstraksi. MHRise membaca file langsung dari lokasinya.");
        M.put("Choose game folder", "Pilih folder game");
        M.put("GPU driver", "Driver GPU");
        M.put("EXAMPLE FOLDER", "CONTOH FOLDER");
        M.put("Use the ExeFS from this update and the base RomFS with the update applied.\n\nSetup searches the folder you choose and its subfolders. Keep each DLC’s title ID in its folder name.\n\nNext, choose a writable folder for saves and settings.", "Gunakan ExeFS dari update ini dan RomFS dasar yang sudah diberi update.\n\nPenyiapan akan mencari di folder yang Anda pilih beserta subfoldernya. Pertahankan ID judul tiap DLC pada nama foldernya.\n\nSetelah itu, pilih folder yang bisa ditulisi untuk data simpanan dan pengaturan.");
        M.put("DATA FOLDER", "FOLDER DATA");
        M.put("CHOOSE YOUR GAME FOLDER", "PILIH FOLDER GAME");
        M.put("Choose a writable folder for your saves, shader cache, log and settings.", "Pilih folder yang bisa ditulisi untuk data simpanan, cache shader, log, dan pengaturan.");
        M.put("Open the folder containing ExeFS and RomFS, then select “Use this folder”.", "Buka folder berisi ExeFS dan RomFS, lalu pilih “Gunakan folder ini”.");
        M.put("Storage", "Penyimpanan");
        M.put("⬆   Up", "⬆   Naik");
        M.put("No subfolders", "Tidak ada subfolder");
        M.put("Use this folder", "Gunakan folder ini");
        M.put("New folder here", "Folder baru di sini");
        M.put("Could not create a folder in ", "Tidak bisa membuat folder di ");
        M.put("Cancel", "Batal");
        M.put("CHECKING GAME FILES…", "MEMERIKSA FILE GAME…");
        M.put("Could not save the folder selection. ", "Pilihan folder tidak bisa disimpan. ");
        M.put("SAVES AND SETTINGS", "DATA SIMPANAN DAN PENGATURAN");
        M.put("Game files verified. Choose where to keep your saves and settings.", "File game terverifikasi. Pilih tempat menyimpan data dan pengaturan.");
        M.put("DATA FOLDER CONTENTS", "ISI FOLDER DATA");
        M.put("WHERE TO KEEP SAVES", "LOKASI DATA SIMPANAN");
        M.put("A separate data folder makes saves easier to back up and lets you keep game files on a read-only card. You can also use the game folder if it is writable.", "Folder data terpisah memudahkan pencadangan dan memungkinkan file game disimpan di kartu yang hanya bisa dibaca. Folder game juga bisa dipakai jika dapat ditulisi.");
        M.put("Choose data folder", "Pilih folder data");
        M.put("Use the game folder", "Gunakan folder game");
        M.put("COPYING SAVES…", "MENYALIN DATA SIMPANAN…");
        M.put("SETTING UP…", "MENYIAPKAN…");
        M.put("Choose a valid game folder first.", "Pilih folder game yang valid dulu.");
        M.put("Could not create the folder.", "Tidak bisa membuat folder.");
        M.put("Could not use ", "Tidak bisa menggunakan ");
        M.put("Using the saves already in ", "Memakai data simpanan yang sudah ada di ");
        M.put("Saves and settings copied. The originals are in ", "Data simpanan dan pengaturan sudah disalin. Aslinya ada di ");
        M.put("Ready to start.", "Siap dimulai.");
        M.put("Check the items marked below.", "Periksa item yang ditandai di bawah.");
        M.put("GAME FOLDER", "FOLDER GAME");
        M.put("None selected", "Belum dipilih");
        M.put("Game version ", "Versi game ");
        M.put("ExeFS not found. Look for the folder with main and main.npdm.", "ExeFS tidak ditemukan. Cari folder yang berisi main dan main.npdm.");
        M.put("Game RomFS", "RomFS game");
        M.put("RomFS not found.", "RomFS tidak ditemukan.");
        M.put("·  No DLC (optional)", "·  Tanpa DLC (opsional)");
        M.put(" DLC skipped. Keep the title ID in each folder name.", " DLC dilewati. Pertahankan ID judul pada tiap nama folder.");
        M.put("Saves, cache and log alongside game files", "Data simpanan, cache, dan log bersama file game");
        M.put("Saves, cache and log", "Data simpanan, cache, dan log");
        M.put("·  Has saves", "·  Ada data simpanan");
        M.put("·  No saves yet", "·  Belum ada data simpanan");
        M.put("Choose a folder for saves.", "Pilih folder untuk data simpanan.");
        M.put("Start game", "Mulai game");
        M.put("Game folder", "Folder game");
        M.put("Data folder", "Folder data");
        M.put("Could not update TU_DEBUG in ", "Tidak bisa memperbarui TU_DEBUG di ");
        M.put("Could not prepare PC mod patches: ", "Tidak bisa menyiapkan patch mod PC: ");
        M.put("Loose natives folder…", "Folder natives lepas…");
        M.put("Getting the natives folder ready", "Menyiapkan folder natives");
        M.put("SETTINGS", "PENGATURAN");
        M.put("Display", "Tampilan");
        M.put("Graphics", "Grafis");
        M.put("Frame generation", "Pembuatan frame");
        M.put("Performance", "Performa");
        M.put("Touch controls", "Kontrol sentuh");
        M.put("Controller", "Kontroler");
        M.put("Multiplayer", "Multipemain");
        M.put("Saves", "Data simpanan");
        M.put("Mods & cheats", "Mod & cheat");
        M.put("Debug", "Debug");
        M.put("Menu", "Menu");
        M.put("Menu language", "Bahasa menu");
        M.put("Language for setup and settings.", "Bahasa untuk penyiapan dan pengaturan.");
        M.put("Menu size", "Ukuran menu");
        M.put("Your data folder\n├─ save          saved game\n├─ save.bak      save backup\n├─ shaders       shader cache\n└─ mhr.ini       settings", "Folder data Anda\n├─ save          data game\n├─ save.bak      cadangan\n├─ shaders       cache shader\n└─ mhr.ini       pengaturan");
        M.put("Your game folder", "Folder game Anda");
        M.put("└─ DLC (optional)", "└─ DLC (opsional)");
        M.put("     <title ID>/romfs", "     <ID judul>/romfs");
        M.put("Your data folder", "Folder data Anda");
        M.put("├─ save          saved game", "├─ save          data game");
        M.put("├─ save.bak      save backup", "├─ save.bak      cadangan");
        M.put("├─ shaders       shader cache", "├─ shaders       cache shader");
        M.put("└─ mhr.ini       settings", "└─ mhr.ini       pengaturan");
    }

    static String get(String english) {
        String s = M.get(english);
        return s != null ? s : english;
    }
}
