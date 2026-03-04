package service;

import java.time.LocalDate;
import java.time.Period;

public class ValidateService {

    public static boolean isValidDOB(LocalDate dob) {
        int age = Period.between(dob, LocalDate.now()).getYears();
        return age >= 15 && age <= 110;
    }

    public static boolean isValidDiem(double diem) {
        return diem >= 0.0 && diem <= 10.0;
    }

    public static boolean isValidNganh(String nganh) {
        return nganh.equals("CNTT") || nganh.equals("KTPM");
    }

    public static boolean isValidMaSV(String ma, String nganh) {
        if (!ma.matches("\\d{10}")) return false;

        if (nganh.equals("CNTT"))
            return ma.startsWith("455105");
        else
            return ma.startsWith("455109");
    }

    public static String chuanHoaTen(String ten) {
        ten = ten.trim().toLowerCase();
        String[] words = ten.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
              .append(w.substring(1))
              .append(" ");
        }
        return sb.toString().trim();
    }
}