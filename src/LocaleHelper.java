/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.time.DayOfWeek;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/**
 *
 * @author HP
 */
public class LocaleHelper {

    // Mengembalikan Locale Bahasa Indonesia
    public static Locale getIndonesianLocale() {
        return new Locale("id", "ID");
    }

    // Fungsi untuk menerjemahkan nama hari
    public static String translateDayToIndonesian(DayOfWeek day) {
        Map<DayOfWeek, String> hari = new HashMap<>();
        hari.put(DayOfWeek.MONDAY, "Senin");
        hari.put(DayOfWeek.TUESDAY, "Selasa");
        hari.put(DayOfWeek.WEDNESDAY, "Rabu");
        hari.put(DayOfWeek.THURSDAY, "Kamis");
        hari.put(DayOfWeek.FRIDAY, "Jumat");
        hari.put(DayOfWeek.SATURDAY, "Sabtu");
        hari.put(DayOfWeek.SUNDAY, "Minggu");
        return hari.get(day);
    }
}

