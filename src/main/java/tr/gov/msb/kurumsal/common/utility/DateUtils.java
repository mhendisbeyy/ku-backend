package tr.gov.msb.kurumsal.common.utility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.datatype.XMLGregorianCalendar;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

import static java.lang.StrictMath.abs;

/**
 * @author Kutay Çelebi
 * @since 15.04.2019     17:02
 */

@SuppressWarnings({"WeakerAccess", "unused"})
public class DateUtils {

    public static final int YILDAKI_AY = 12;
    public static final int YILDAKI_GUN = 365;
    public static final int AYDAKI_GUN = 30;
    public static final int GUNDEKI_SAAT = 24;
    public static final int SAATTEKI_DAKIKA = 60;
    public static final int DAKIKADAKI_SANIYE = 60;
    public static final int SAATTEKI_SANIYE = SAATTEKI_DAKIKA * DAKIKADAKI_SANIYE;
    public static final int SANIYEDEKI_MILISANIYE = 1000;
    public static final int GUNDEKI_SANIYE = GUNDEKI_SAAT *
            SAATTEKI_DAKIKA *
            DAKIKADAKI_SANIYE;
    public static final int GUNDEKI_MILISANIYE = GUNDEKI_SAAT *
            SAATTEKI_DAKIKA *
            DAKIKADAKI_SANIYE *
            SANIYEDEKI_MILISANIYE;
    public static final int DAKIKADAKI_MILISANIYE = DAKIKADAKI_SANIYE * SANIYEDEKI_MILISANIYE;
    public static final int SAATTEKI_MILISANIYE = 3600000;
    /**
     * HH:mm
     */
    public static final String HOUR_MIN_FORMAT_STR = "HH:mm";
    /**
     * HH:mm
     */
    public static final DateTimeFormatter HOUR_MIN_FORMAT = DateTimeFormatter.ofPattern(HOUR_MIN_FORMAT_STR);
    /**
     * HH:mm:ss
     */
    public static final String HOUR_MIN_SEC_FORMAT_STR = "HH:mm:ss";
    /**
     * HH:mm:ss
     */
    public static final DateTimeFormatter HOUR_MIN_SEC_FORMAT = DateTimeFormatter.ofPattern(HOUR_MIN_SEC_FORMAT_STR);
    /**
     * dd/MM
     */
    public static final String MONTH_YEAR_FORMAT_STR = "dd/MM";
    /**
     * dd/MM
     */
    public static final DateTimeFormatter MONTH_YEAR_FORMAT = DateTimeFormatter.ofPattern(MONTH_YEAR_FORMAT_STR);
    /**
     * dd/MM/yyyy
     */
    public static final String TR_DATE_FORMAT_STR = "dd/MM/yyyy";
    public static final String ENT_SOAP_DATE_FORMAT_STR = "yyyy-MM-dd'T'HH:mm:ss";
    /**
     * dd/MM/yyyy
     */
    public static final String TR_DATE_FORMAT_PLACEHOLDER = "__/__/____";
    /**
     * dd/MM/yyyy
     */
    public static final String TR_HOUR_FORMAT_PLACEHOLDER = "__:__";
    /**
     * __/__/____
     */
    public static final DateTimeFormatter TR_DATE_FORMAT = DateTimeFormatter.ofPattern(TR_DATE_FORMAT_STR);
    /**
     * dd/MM/yyyy HH:mm
     */
    public static final String TR_DATETIME_FORMAT_STR = "dd/MM/yyyy HH:mm";
    /**
     * dd/MM/yyyy HH:mm
     */
    public static final DateTimeFormatter TR_DATETIME_FORMAT = DateTimeFormatter.ofPattern(TR_DATETIME_FORMAT_STR);
    /**
     * dd/MM/yyyy HH:mm:ss
     */
    public static final String TR_DATETIME_SECOND_FORMAT_STR = "dd/MM/yyyy HH:mm:ss";
    /**
     * dd/MM/yyyy HH:mm:ss
     */
    public static final DateTimeFormatter TR_DATETIME_SECOND_FORMAT =
            DateTimeFormatter.ofPattern(TR_DATETIME_SECOND_FORMAT_STR);
    /**
     * dd/MM/yyyy HH:mm:ss
     */
    public static final String TR_DATETIME_DMHM_FORMAT_STR = "dd/MM HH:mm";

    /**
     * yyyyMM
     */
    public static final String ASAL_YYYYMM_FORMAT_STR = "yyyyMM";
    /**
     * dd/MM/yyyy HH:mm:ss
     */
    public static final DateTimeFormatter TR_DATETIME_DMHM_FORMAT = DateTimeFormatter.ofPattern(TR_DATETIME_DMHM_FORMAT_STR);
    /**
     * yyyyMMdd_HHmmss (Dosya adı sonlarına eklemek amaçlı)
     */
    public static final String DATETIME_FILE_NAME_FORMAT_STR = "yyyyMMdd_HHmmss";
    /**
     * yyyyMMdd_HHmmss (Dosya adı sonlarına eklemek amaçlı)
     */
    public static final DateTimeFormatter DATETIME_FILE_NAME_FORMAT =
            DateTimeFormatter.ofPattern(DATETIME_FILE_NAME_FORMAT_STR);
    /**
     * yyyyMMddTHHmmss (Google ve Outlook Calendar)
     */
    public static final String DATETIME_FILE_NAME_FORMAT_CALENDAR_STR = "yyyyMMdd'T'HHmmss";

    public static final String CONVERTER_DATE_FORMAT = "dd-MM-yyyy hh:mm";


    /**
     * yyyyMMddTHHmmss (Google ve Outlook Calendar)
     */
    public static final DateTimeFormatter DATETIME_FILE_NAME_FORMAT_CALENDAR = DateTimeFormatter.ofPattern(
            DATETIME_FILE_NAME_FORMAT_CALENDAR_STR);
    public static final String ORACLE_TR_DATE_FORMAT = "DD.MM.YYYY";
    public static final String ORACLE_TR_DATETIME_FORMAT = "DD.MM.YYYY HH24:MI:SS";
    public static final String DATE_YYYYAAGG_FORMAT_STR = "yyyyMMdd";
    public static final DateTimeFormatter DATE_YYYYAAGG_FORMAT = DateTimeFormatter.ofPattern(DATE_YYYYAAGG_FORMAT_STR);
    public static final String TIME_ZONE = "GMT+3";
    private static final Logger LOGGER = LoggerFactory.getLogger(DateUtils.class);
    private static final String YIL = "yıl";
    private static final String AY = "ay";
    private static final String GUN = "gün";
    private static final String SAAT = "sa";
    private static final String DAKIKA = "dk";
    private static final String SANIYE = "sn";

    private static final String MSG_TARIH_BOS = "Tarih boş olamaz.";

    private DateUtils() {
        //Bu sınıfın initlenmemesi için, default olarak public olan constructor private yapıldı.
    }

    /**
     * Verilen tarihi, "beginning" true ise o günün başlangıç zamanına, false ise bitiş zamanına setler.
     * ör: 26.04.2007 10:34:21:111 -> true ise 26.04.2007 00:00:00:000, false ise 26.04.2007 23:59:59:999
     */
    public static Date tarihResetle(Date date, boolean beginning) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        if (beginning) {
            calendar.set(Calendar.HOUR_OF_DAY, 0);
        } else {
            calendar.set(Calendar.HOUR_OF_DAY, 23);
        }
        saatResetle(calendar, beginning);
        return calendar.getTime();
    }

    /**
     * Verilen tarihi, başlangıç zamanına setler.
     * ör: 26.04.2007 10:34:21:111 -> 26.04.2007 00:00:00:000
     */
    public static Date tarihResetle(Date date) {
        return tarihResetle(date, true);
    }

    /**
     * Verilen tarihteki saate dokunmadan dakika-saniye-milisaniyeyi resetler
     * <p>
     * <p>
     * Eğer beginning true ise başlangıca değil ise bitişe setler.
     *
     * <code>
     * Örn.26.04.2007 10:34:21:111 -> true 26.04.2007 10:00:00:000 -> false  26.04.2007 10:59:59:999
     * </code>
     */
    public static Date saatResetle(Date date, boolean beginning) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        saatResetle(calendar, beginning);
        return calendar.getTime();
    }

    /**
     * Verilen tarihteki saate dokunmadan dakika-saniye-milisaniyeyi resetler
     */
    public static Date saatResetle(Date date) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        saatResetle(calendar, true);
        return calendar.getTime();
    }

    public static void saatResetle(Calendar calendar, boolean beginning) {
        if (beginning) {
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
        } else {
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            calendar.set(Calendar.MILLISECOND, 999);
        }
    }

    /**
     * Verilen tarihin gün sonunu verir <code>23:59:00:000</code>
     */
    public static Date gunSonu(Date date) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * Verilen tarihin gün başinı verir verir <code>00:00:00:000</code>
     */
    public static Date gunBasi(Date date) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * Verilen tarihin yılının gün sonunu verir <code>23:59:00:000</code>
     */
    public static Date yilSonu(Date date) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        calendar.set(Calendar.MONTH, 11);
        calendar.set(Calendar.DAY_OF_MONTH, 31);
        return calendar.getTime();
    }

    public static Calendar date2cal(Date d) {
        Calendar c = Calendar.getInstance();
        c.setTime(d);
        return c;
    }

    /**
     * Verilen Date nesnesini <code>dd/MM/yyyy</code> (25.05.2007 gibi) formatında döndürür.
     */
    public static String date2Str(Date date) {
        if (date != null) {
            date = new Date(date.getTime());    // Entity'den modele convert edilirken java.sql.Date tipinde kalma durumu olduğundan eklendi bu satır.
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(TR_DATE_FORMAT);
        }
        return null;
    }

    public static String date2Str(Date date, String format) {
        if (date != null) {
            date = new Date(date.getTime());    // Entity'den modele convert edilirken java.sql.Date tipinde kalma durumu olduğundan eklendi bu satır.
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            DateTimeFormatter pattern = DateTimeFormatter.ofPattern(format);
            return ldt.format(pattern);
        }
        return null;
    }

    /**
     * Verilen Date nesnesini <code>dd/MM/yyyy HH:mm</code> formatına döndürür.
     */
    public static String dateTime2Str(Date date) {
        if (date != null) {
            date = new Date(date.getTime());    // Entity'den modele convert edilirken java.sql.Date tipinde kalma durumu olduğundan eklendi bu satır.
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(TR_DATETIME_FORMAT);
        }

        return null;
    }

    public static String formatDateToString(Date date, String format) {
        if (date != null) {
            date = new Date(date.getTime());    // Entity'den modele convert edilirken java.sql.Date tipinde kalma durumu olduğundan eklendi bu satır.
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(DateTimeFormatter.ofPattern(format));
        }
        return null;
    }

    public static String dateTime2Str(LocalDateTime date) {
        if (date != null) {
            return date.format(TR_DATETIME_FORMAT);
        }

        return null;
    }

    /**
     * Verilen Date nesnesini <code>dd/MM/yyyy HH:mm:ss</code> formatına döndürür.
     */
    public static String dateTimeSecond2Str(Date date) {
        if (date != null) {
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(TR_DATETIME_SECOND_FORMAT);
        }
        return null;
    }

    /**
     * Verilen Date nesnesini <code>HH:mm</code> formatına döndürür.
     */
    public static String time2Str(Date date) {
        if (date != null) {
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(DateTimeFormatter.ofPattern(HOUR_MIN_FORMAT_STR));
        }
        return null;
    }

    /**
     * Verilen Date nesnesini <code>HH:mm:ss</code> formatına döndürür.
     */
    public static String timeSecond2Str(Date date) {
        if (date != null) {
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(HOUR_MIN_SEC_FORMAT);
        }
        return null;
    }

    public static String halfTime2Str(Date date) {
        if (date != null) {
            String strValue = time2Str(date);
            String[] arr = strValue.split(":");
            int h = Integer.parseInt(arr[0]);
            int m = Integer.parseInt(arr[1]);
            if (m > 30) {
                arr[0] = String.valueOf(h + 1);
                arr[1] = "00";
            } else arr[1] = "30";

            strValue = arr[0] + ":" + arr[1];
            return strValue;
        }
        return null;
    }

    /**
     * Verilen formattaki string'i Date nesnesine çevirir.
     */
    public static Date str2Date(String str, String format) {
        if (!BaseUtils.isEmpty(str)) {
            LocalDate date = LocalDate.parse(str, DateTimeFormatter.ofPattern(format));
            return Date.from(date.atStartOfDay(zoneIdGetir()).toInstant());
        }
        return null;
    }

    /**
     * Verilen <code>dd/MM/yyyy</code> (25.05.2007 gibi) formatındaki string'i Date nesnesine çevirir.
     */
    public static Date str2Date(String str) {
        if (!BaseUtils.isEmpty(str)) {
            LocalDate date = LocalDate.parse(str, TR_DATE_FORMAT);
            return Date.from(date.atStartOfDay(zoneIdGetir()).toInstant());
        }
        return null;
    }

    /**
     * Verilen <code>dd/MM/yyyy HH:MM:SS</code> (25.05.2007 10:50:57 gibi) formatındaki string'i Date nesnesine çevirir.:
     */
    public static Date str2DateTimeSecond(String str) {
        if (!BaseUtils.isEmpty(str)) {
            LocalDate date = LocalDate.parse(str, TR_DATETIME_SECOND_FORMAT);
            return Date.from(date.atStartOfDay(zoneIdGetir()).toInstant());
        }
        return null;
    }

    /**
     * Verilen <code>dd/MM/yyyy HH:mm </code> (25.05.2007 14:30 gibi) formatındaki string'i Date nesnesine çevirir.
     */
    public static Date str2DateTime(String str) {
        if (!BaseUtils.isEmpty(str)) {
            SimpleDateFormat formatter = new SimpleDateFormat(TR_DATETIME_FORMAT_STR);
            try {
                return formatter.parse(str);
            } catch (ParseException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * Verilen <code>HH:mm </code> (14:30 gibi) formatındaki string'i Date nesnesine çevirir.
     */
    public static Date str2Time(String str) {
        if (!BaseUtils.isEmpty(str)) {
            SimpleDateFormat formatter = new SimpleDateFormat(HOUR_MIN_FORMAT_STR);
            try {
                return formatter.parse(str);
            } catch (ParseException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * Verilen gun, ay ve yil değerlerine göre Date nesnesi oluşturur.<br>
     * aylar 0' dan başlar.<br>
     * tarihOlustur( 1 , 0 , 2000 ) -> 1 Ocak 2000
     */
    public static Date tarihOlustur(int gun, int ay, int yil) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.set(yil, ay, gun, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * Verilen gun, hafta ve yil değerlerine göre Date nesnesi oluşturur.<br>
     * aylar 0' dan başlar.<br>
     */
    public static Date haftaIleTarihOlustur(int gun, int hafta, int yil) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setWeekDate(yil, hafta, gun);
        calendar.set(Calendar.HOUR, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * Verilen gun, ay, yil, saat, dakika, saniye ve milisaniye değerlerine göre tarih oluşturur.
     */
    public static Date tarihOlustur(
            int gun, int ay, int yil,
            int hour, int minute, int second, int millisecond) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.set(yil, ay, gun, hour, minute, second);
        calendar.set(Calendar.MILLISECOND, millisecond);
        return calendar.getTime();
    }

    /**
     * Verilen String ve Pattern ile Date nesnesi olusturur.
     */
    public static Date tarihOlustur(String deger, String pattern) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        try {
            return simpleDateFormat.parse(deger);
        } catch (ParseException e) {
            LOGGER.error("Date nesnesi olusturulamadi.");
            return null;
        }

    }

    /**
     * Verilen saat, dakika değerlerine göre tarih oluşturur.
     */
    public static Date saatOlustur(
            int hour, int minute) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        return calendar.getTime();
    }


    /**
     * Bir tarihe istenen değişiklikleri yapar.
     * (gün,ay,yıl,saat,dakika,saniye,milisaniye)
     * 0,0,0,0,0,0,0 -> bir değişiklik yok
     * 0,0,1,0,0,0,0 -> günü artır
     * 0,0,-1,0,0,0,0 -> günü azalt		(Ziya)
     */
    public static Date tarihDegistir(
            Date givenDate,
            int day, int month, int year, int hour, int minute, int second) {
        if (givenDate == null)
            return null;
        Date date = new Date(givenDate.getTime());
        Calendar c = new GregorianCalendar();
        c.setTime(date);

        if (day != 0)
            c.add(Calendar.DATE, day);
        if (month != 0)
            c.add(Calendar.MONTH, month);
        if (year != 0)
            c.add(Calendar.YEAR, year);
        if (hour != 0)
            c.add(Calendar.HOUR, hour);
        if (minute != 0)
            c.add(Calendar.MINUTE, minute);
        if (second != 0)
            c.add(Calendar.SECOND, second);
        return c.getTime();
    }

    /**
     * Bir tarihe istenen değişiklikleri yapar.<br>
     * tarihDegistirYeni(date, Calendar.MONTH, 1) -> aya 1 ekler.<br>
     * tarihDegistirYeni(date, Calendar.DATE, -1) -> günden 1 çıkarır.<br>
     * tarihDegistirYeni(date, Calendar.DATE, 2, Calendar.YEAR, 2) -> gün ve yıla 2 ekler.<br>
     */
    public static Date tarihDegistirYeni(Date givenDate, int... params) {
        if (givenDate == null || params == null || params.length == 0)
            return givenDate;
        if (params.length % 2 != 0) {
            throw new UnsupportedOperationException("Parametre sayısı çift olmalı");
        }

        Date date = new Date(givenDate.getTime());
        Calendar c = new GregorianCalendar();
        c.setTime(date);

        for (int i = 0; i < params.length; i += 2) {
            if ((params[i] == Calendar.HOUR || params[i] == Calendar.HOUR_OF_DAY)
                    &&
                    c.get(Calendar.DATE) == 29 &&
                    c.get(Calendar.YEAR) == 2015 &&
                    c.get(Calendar.MONTH) == 2 &&
                    params[i + 1] > 2) {
                c.add(params[i], params[i + 1] - 1);
            } else
                c.add(params[i], params[i + 1]);
        }

        return c.getTime();
    }

    public static Date combineDateTime(Date date, Date time) {
        Calendar calendarA = Calendar.getInstance();
        calendarA.setTime(date);
        Calendar calendarB = Calendar.getInstance();
        calendarB.setTime(time);

        calendarA.set(Calendar.HOUR_OF_DAY, calendarB.get(Calendar.HOUR_OF_DAY));
        calendarA.set(Calendar.MINUTE, calendarB.get(Calendar.MINUTE));
        calendarA.set(Calendar.SECOND, calendarB.get(Calendar.SECOND));
        calendarA.set(Calendar.MILLISECOND, calendarB.get(Calendar.MILLISECOND));

        return calendarA.getTime();
    }

    /**
     * Verilen tarihin saatini 12:00:00:000 yapar.
     */
    public static Date tarihOrtasi(Date date) {

        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);

        calendar.set(Calendar.HOUR, 12);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }

    /**
     * Tarih değerinin dakika bilgisini döndürür. [0-59]
     */
    public static int saatinKacinciDakikasi(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.MINUTE);
    }

    /**
     * Verilen tarihin dakikasını döndürür.
     */
    public static int dakikaninKacinciSaniyesi(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.SECOND);
    }

    /**
     * Verilen tarihin mili saniyesini döndürür.
     */
    public static int saniyeninKacinciMilisaniyesi(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.MILLISECOND);
    }

    /**
     * Tarih değerinin saat bilgisini döndürür. [0-23]
     */
    public static int gununKacinciSaati(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.HOUR_OF_DAY);
    }

    /**
     * Tarih değerinin gün bilgisini döndürür. (Haftanın kaçıncı günü olduğunu; 1-7; [1=Pazar, 7=Cumartesi])
     */
    public static int haftaninKacinciGunu(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.DAY_OF_WEEK);
    }

    /**
     * Haftanın kaçıncı günü olduğunu TR 1-7; [1=Pazartesi, 7=Pazar]
     */
    public static int haftaninKacinciGunuTr(Date date) {
        int dayOfWeek = haftaninKacinciGunu(date) - 1;
        if (dayOfWeek == 0)
            dayOfWeek = 7;
        return dayOfWeek;
    }

    /**
     * Tarih değerinin gün bilgisini döndürür. (Ayın kaçı olduğu; 1-31)
     */
    public static int ayinKacinciGunu(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * Tarih değerinin ay bilgisini döndürür. (Kaçıncı ay olduğunu; 0-11; [0=Ocak,11=Aralık])
     */
    public static int yilinKacinciAyi(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.MONTH);
    }

    /**
     * Pazar günlerinde sonraki haftaya geçiyor, dikkat
     */
    public static int yilinKacinciHaftasi(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.WEEK_OF_YEAR);
    }

    /**
     * Aylar 1 den başlar.
     */
    public static int hangiAy(Date date) {
        return yilinKacinciAyi(date) + 1;
    }

    /**
     * Tarih değerinin yıl bilgisini döndürür. (Hangi yıl olduğunu; 1900-2100)
     */
    public static int hangiYil(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.YEAR);
    }

    /**
     * Mevcut tarihin değerinin yıl bilgisini döndürür. (Hangi yıl olduğunu; 1900-2100)
     */
    public static int mevcutYil() {
        return hangiYil(new Date());
    }

    /**
     * Mevcut Ayın bilgisini döndürür. (Hangi yıl olduğunu; 1900-2100)
     */
    public static Date mevcutAyIlkTarihi() {
        Calendar cal = new GregorianCalendar();
        cal.setTime(new Date());
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return cal.getTime();
    }

    /**
     * Mevcut Ayın bilgisini döndürür. (Hangi yıl olduğunu; 1900-2100)
     */
    public static Date mevcutAySonTarihi() {
        Calendar cal = new GregorianCalendar();
        cal.setTime(new Date());
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.add(Calendar.MONTH, 1);
        cal.add(Calendar.DATE, -1);
        return cal.getTime();
    }

    public static int hangiYilKisa(Date date) {
        return hangiYil(date) % 100;
    }

    /**
     * Mevcut tarihin değerinin kisa yıl bilgisini döndürür. (Hangi yıl olduğunu; 1900-2100)
     */
    public static int mevcutYilKisa() {
        return hangiYilKisa(new Date());
    }

    /**
     * Verilen ay ve yilin ilk tarihini dondurur, aylar 0'dan baslar. ( 01.MON.YEAR 00:00:00:000 )
     */
    public static Date ayinIlkTarihi(int month, int year) {
        Calendar calendar = new GregorianCalendar(year, month, 1);
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
        calendar.setTime(tarihResetle(calendar.getTime(), true));
        return calendar.getTime();
    }

    public static Date yilArttirAyinSonGunuDegistir(Date date, int yil) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(Calendar.YEAR, yil);
        instance.set(Calendar.DAY_OF_MONTH, instance.getActualMaximum(Calendar.DAY_OF_MONTH));
        return instance.getTime();
    }

    /**
     * Verilen ay ve yilin son tarihini dondurur, aylar 0'dan baslar. ( [28-29-30-31].MON.YEAR 23:59:59:999 )
     */
    public static Date ayinSonTarihi(int month, int year) {
        Calendar calendar = new GregorianCalendar(year, month, 1);
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.setTime(tarihResetle(calendar.getTime(), false));
        return calendar.getTime();
    }

    /**
     * Verilen yilin ilk tarihini dondurur ( 01.Oca.XXXX 00:00:00:000 )
     */
    public static Date yilinIlkTarihi(int year) {
        Calendar calendar = new GregorianCalendar();
        calendar.set(year, Calendar.JANUARY, 1);
        calendar.setTime(tarihResetle(calendar.getTime(), true));
        return calendar.getTime();
    }

    /**
     * Verilen yilin son tarihini dondurur ( 31.Ara.XXXX 23:59:59:999 )
     */
    public static Date yilinSonTarihi(int year) {
        Calendar calendar = new GregorianCalendar();
        calendar.set(year, Calendar.DECEMBER, 31);
        calendar.setTime(tarihResetle(calendar.getTime(), false));
        return calendar.getTime();
    }

    /**
     * gun sayisini gun,ay,yil formatinda dondurur. (1 yıl=365 gün, 1 ay=30 gün)
     * 75 gun -> 15 gun, 2 ay, 0 yil
     */
    public static int[] gun2Tarih(int days) {
        int[] intArray = new int[3];

        intArray[2] = days / YILDAKI_GUN;
        days %= YILDAKI_GUN;
        intArray[1] = days / AYDAKI_GUN;
        days %= AYDAKI_GUN;
        intArray[0] = days;

        return intArray;
    }

    /**
     * gun sayisini xx yıl, xx ay, xx gun formatinda srting dondurur. (1 yıl=365 gün, 1 ay=30 gün)
     * 75 gun -> 0 yıl, 2 ay, 15 gün
     */

    public static String gunAyYilText(int days) {
        int[] gunAyYilArray = gun2Tarih(days);
        String virgul = ", ";
        String bosluk = " ";

        return gunAyYilArray[2] + bosluk + YIL + virgul +
                gunAyYilArray[1] + bosluk + AY + virgul +
                gunAyYilArray[0] + bosluk + GUN;
    }

    public static String yilAyGunText(Period period) {
        return period.getYears() + " " + YIL + ", " + period.getMonths() + " " + AY + ", " + period.getDays() + " " + GUN;
    }

    /**
     * gun sayisini  xx ay, yy gun formatinda string dondurur. (1 yıl=360 gün, 1 ay=30 gün)
     * 75 gun -> 2 ay, 15 gün
     */
    public static String ayGunText(int days) {
        int months = 0;
        if (days >= 30) {
            months = days / AYDAKI_GUN;
            days %= AYDAKI_GUN;
        }

        return months + " " + AY + ", " + days + " " + GUN;
    }

    public static String ayGunText(Integer months, Integer days) {
        StringBuilder sb = new StringBuilder(20);

        if (months != null)
            sb.append(months).append(" ").append(AY);

        if (days != null) {
            if (sb.length() > 0)
                sb.append(", ");
            sb.append(days).append(" ").append(GUN);
        }
        return sb.toString();
    }

    /**
     * Tarihdeki gun sayisini dondurur. (1 yıl=360 gün, 1 ay=30 gün)
     */
    public static int convertDateToDay(Date date) {
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        return (localDate.getYear() * YILDAKI_AY * AYDAKI_GUN) + (localDate.getMonthValue() * AYDAKI_GUN) + localDate.getDayOfMonth();
    }

    /**
     * saniyeyi xx gün xx sa xx dk xx sn formatinda string dondurur.
     * 3601 -> 1sa 1sn
     */

    public static String formatliSureText(Long seconds) {
        String sonuc = "";
        if (seconds == null)
            return sonuc;

        int days = (int) (seconds / GUNDEKI_SANIYE);
        seconds %= GUNDEKI_SANIYE;
        int hours = (int) (seconds / SAATTEKI_SANIYE);
        seconds %= SAATTEKI_SANIYE;
        int minutes = (int) (seconds / DAKIKADAKI_SANIYE);
        seconds %= DAKIKADAKI_SANIYE;

        if (seconds > 0)
            sonuc = (seconds + SANIYE) + " " + sonuc;

        if (minutes > 0)
            sonuc = (minutes + DAKIKA) + " " + sonuc;

        if (hours > 0)
            sonuc = (hours + SAAT) + " " + sonuc;

        if (days > 0)
            sonuc = (days + GUN) + " " + sonuc;

        return sonuc.trim();
    }

    /**
     * İki tarihi arasındaki zaman farkını milisaniye olarak döndürür.
     * Herhangi biri null ise 0 time = 0 alır
     */
    public static Long zamanFarki(Date d1, Date d2) {
        return (d1 != null ? d1.getTime() : 0L) - (d2 != null ? d2.getTime() : 0L);
    }

    /**
     * İki tarihi arasındaki zaman farkını dakika olarak döndürür.
     * Herhangi biri null ise 0 time = 0 alır
     */
    public static Long zamanFarkiDakika(Date d1, Date d2) {
        return (abs((d1 != null ? d1.getTime() : 0L) - (d2 != null ? d2.getTime() : 0L)) / (SANIYEDEKI_MILISANIYE)) /
                (SAATTEKI_DAKIKA);
    }

    /**
     * İki tarihi arasındaki zaman farkını saat olarak döndürür.
     * Herhangi biri null ise 0 time = 0 alır
     */
    public static Long zamanFarkiSaat(Date d1, Date d2) {
        return ((abs((d1 != null ? d1.getTime() : 0L) - (d2 != null ? d2.getTime() : 0L)) / (SANIYEDEKI_MILISANIYE)) / (DAKIKADAKI_SANIYE)) / (SAATTEKI_DAKIKA);
    }


    public static long tamYilFarki(Date baslangicTarihi, Date bitisTarihi) {
        LocalDate d1 = convertToLocalDate(baslangicTarihi);
        LocalDate d2 = convertToLocalDate(bitisTarihi);
        return Period.between(d1, d2).getYears();
    }


    /**
     * Şuanki tarihi döner.
     */
    public static Date suAnkiTarih() {
        return new Date();
    }

    /**
     * Şuanki tarihi saatsiz döner.
     */
    public static Date suAnkiSadeceTarih() {
        return getSadeceTarih(new Date());
    }

    /**
     * Verilen iki tarihin zaman değerlerini goz ardi edip kiyaslar.
     */
    public static boolean tarihKiyasla(Date value1, Date value2) {
        if (value1 != null && value2 != null) {
            Calendar val1 = new GregorianCalendar();
            val1.setTime(value1);
            Calendar val2 = new GregorianCalendar();
            val2.setTime(value2);
            return val1.get(Calendar.DAY_OF_YEAR) == val2.get(Calendar.DAY_OF_YEAR) &&
                    val1.get(Calendar.YEAR) == val2.get(Calendar.YEAR);
        } else return value1 == null && value2 == null;
    }

    /**
     * Verilen iki tarihten tarih ve saat değerlerini baz alarak kiyaslar.Ilk tarih ikinci tarihten kücükse -1, tarihler ve saatler eşit ise 0, büyük ise 1 döner(Alper).
     */
    public static int tarihSaatKiyasla(Date date1, Date date2) {
        Calendar val1 = new GregorianCalendar();
        val1.setTime(date1);
        Calendar val2 = new GregorianCalendar();
        val2.setTime(date2);

        if (val1.get(Calendar.DATE) < val2.get(Calendar.DATE)) {
            return -1;
        } else if (val1.get(Calendar.DATE) == val2.get(Calendar.DATE)) {
            return saatKiyasla(date1, date2);
        } else {
            return 1;
        }
    }

    /**
     * Verilen iki tarihten saat değerlerini baz alarak kiyaslama yapar.Ilk tarihteki saat ikinci tarihteki saatten kücükse -1, eşitse 0, büyük ise 1 döner(Alper).
     */
    public static int saatKiyasla(Date date1, Date date2) {
        Calendar val1 = new GregorianCalendar();
        val1.setTime(date1);
        Calendar val2 = new GregorianCalendar();
        val2.setTime(date2);
        return Integer.compare(val1.get(Calendar.HOUR_OF_DAY), val2.get(Calendar.HOUR_OF_DAY));
    }

    /**
     * Verilen iki tarihten saat ve dakika değerlerini baz alarak kiyaslar.Ilk tarih ikinci tarihten kücükse -1, eşitse 0, büyük ise 1 döner(Alper).
     */
    public static int saatDakikaKiyasla(Date date1, Date date2) {
        Calendar val1 = new GregorianCalendar();
        Calendar val2 = new GregorianCalendar();
        val1.setTime(date1);
        val2.setTime(date2);

        if (val1.get(Calendar.HOUR_OF_DAY) < val2.get(Calendar.HOUR_OF_DAY) || val1.get(Calendar.HOUR_OF_DAY) == val2.get(Calendar.HOUR_OF_DAY) && val1.get(Calendar.MINUTE) < val2.get(Calendar.MINUTE)) {
            return -1;
        } else if (val1.get(Calendar.HOUR_OF_DAY) == val2.get(Calendar.HOUR_OF_DAY) && val1.get(Calendar.MINUTE) == val2.get(Calendar.MINUTE)) {
            return 0;
        } else {
            return 1;
        }
    }


    /**
     * Verilen string değerin tarih olup olmadığını kontrol eder.
     */
    public static Date isDate(String param) {
        final Date d;
        param = param.trim();
        if ((d = DateUtils.str2Date(param)) == null)
            return null;
        if (!param.equals(DateUtils.date2Str(d)))
            return null;
        Date minDate = minDateGetir();
        Date maxDate = maxDateGetir();
        //Date boşmu kontrolleri BaseUtils den bakıldığında sonar kızıyor
        if (minDate == null || maxDate == null) {
            return null;
        } else if (minDate.after(d) || maxDate.before(d)) {
            return null;
        } else {
            return d;
        }


    }

    /**
     * İki tarih aralığının kesişiminin hangi aralık olduğunu bulur. (Zaman kısımlarını önemsemez.)
     */
    public static Date[] tarihAraligiKesisim(Date start1, Date end1, Date start2, Date end2) {
        // hangisinin başlangıcı büyükse
        Date start = tarihResetle(start1).compareTo(tarihResetle(start2)) > 0
                ? tarihResetle(start1)
                : tarihResetle(start2);
        // hangisinin bitişi küçükse
        Date end = tarihResetle(end1).compareTo(tarihResetle(end2)) < 0
                ? tarihResetle(end1)
                : tarihResetle(end2);
        // başlangıç küçük eşit bitişse tarihleri, değilse null döndürür
        return start.compareTo(end) <= 0
                ? new Date[]{start, end}
                : null;
    }



    /**
     * Zaman kısmını önemsemeden, eğer gun bas ve bit arasındaysa (eşit de olabilir) true döndürür.
     */
    public static boolean tarihKesisiyorMu(Date gun, Date bas, Date bit) {
        LocalDate local = convertToLocalDate(gun);
        return convertToLocalDate(bas).compareTo(local) <= 0
                && local.compareTo(convertToLocalDate(bit)) <= 0;
    }

    /**
     * Verilen iki tarihten ikincisinin saatini, ilkinin tarihi alarak birleştirip döndürür. İlk tarih üzerine setleme yapmaz.(Alper).
     */
    public static Date ikinciTarihtekiSaatiIlkineSetle(Date date1, Date date2) {
        Calendar cal1 = new GregorianCalendar();
        cal1.setTime(date1);
        Calendar cal2 = new GregorianCalendar();
        cal2.setTime(date2);
        cal1.set(Calendar.HOUR_OF_DAY, cal2.get(Calendar.HOUR_OF_DAY));
        cal1.set(Calendar.MINUTE, cal2.get(Calendar.MINUTE));
        return cal1.getTime();
    }


    /**
     * İki tarih aralığının kesişiminin hangi aralık olduğunu bulur. (Zaman kısımlarını ile)<br>
     * ör : tarihler aynı saatler -> 10:00-12:00, 11:00-13:00 -> 11:00-12:00 (bitişler dahil kesiştirir)
     */
    public static Date[] tarihZamanAraligiKesisim(Date start1, Date end1, Date start2, Date end2) {
        // hangisinin başlangıcı büyükse
        Date start = start1.compareTo(start2) > 0
                ? start1
                : start2;
        // hangisinin bitişi küçükse
        Date end = end1.compareTo(end2) < 0
                ? end1
                : end2;
        // başlangıç küçük eşit bitişse tarihleri, değilse null döndürür
        return start.compareTo(end) <= 0
                ? new Date[]{start, end}
                : null;
    }

    /**
     * İki tarihin eşit olup olmadığına bakar.
     * Date ve Timestamp sınıflarının equals metodları bir Date ve bir Timestamp nesnesinin zaman bilgileri aynı olsa
     * bile eşit olduğunu bulamıyor.
     * Bu metodun bir parametresi Date diğeri de Timestamp olabilir.
     */
    public static boolean equals(Date d1, Date d2) {
        if (d1 == null && d2 == null)
            return true;
        if (d1 == null || d2 == null)
            return false;
        return d1.getTime() == d2.getTime();
    }

    /**
     * Zaman kısımlarını önemsemeden aynı gün mü kontrolü yapar.
     */
    public static boolean equalsIgnoreTime(Date d1, Date d2) {
        if (d1 == null && d2 == null)
            return true;
        if (d1 == null || d2 == null)
            return false;
        return getSadeceTarih(d1).getTime() == getSadeceTarih(d2).getTime();
    }

    public static Date xmlGregorianCalendarToDate(XMLGregorianCalendar argXmlGregorianCalendar) {
        if (argXmlGregorianCalendar == null)
            return null;
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, argXmlGregorianCalendar.getYear());
        cal.set(Calendar.MONTH, argXmlGregorianCalendar.getMonth());
        cal.set(Calendar.DATE, argXmlGregorianCalendar.getDay());
        cal.set(Calendar.HOUR_OF_DAY, argXmlGregorianCalendar.getHour());
        cal.set(Calendar.MINUTE, argXmlGregorianCalendar.getMinute());
        cal.set(Calendar.SECOND, argXmlGregorianCalendar.getSecond());
        return cal.getTime();
    }

    public static Date getSadeceTarih(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();

    }

    public static String getSadeceSaat(Date argDate) {

        Instant instant = argDate.toInstant();
        LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();

        int hour = ldt.getHour();
        int minute = ldt.getMinute();

        return (hour < 10 ? "0" + hour : hour) + ":" + (minute < 10 ? "0" + minute : minute);

    }

    /**
     * Verilen tarihin bir önceki ayın son gününü döner.
     */
    public static Date getBirOncekiAySonGunu(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.set(Calendar.DATE, 1);
        cal.add(Calendar.DATE, -1);
        return cal.getTime();
    }

    /**
     * Verilen tarihin il gününü döner
     */
    public static Date getAyIlkGunu(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.set(Calendar.DATE, 1);
        return cal.getTime();
    }

    /**
     * Verilen tarihin son gününü döner.
     */
    public static Date getAySonGunu(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.set(Calendar.DATE, 1);
        cal.add(Calendar.MONTH, 1);
        cal.add(Calendar.DATE, -1);
        return cal.getTime();
    }

    /**
     * Verilen tarihin bir sonraki gününü döner.
     */
    public static Date getBirSonrakiGun(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.DATE, 1);
        return cal.getTime();
    }

    /**
     * Verilen tarihten verilen <code>fark</code> kadar sonraki günü döner
     *
     * @param argDate date
     * @param fark    sonraki gün sayısı
     * @return Date
     */
    public static Date getSonrakiGun(Date argDate, int fark) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.DATE, fark);
        return cal.getTime();
    }

    /**
     * Verilen tarihin bir önceki gününü döner.
     */
    public static Date getBirOncekiGun(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.DATE, -1);
        return cal.getTime();
    }

    /**
     * Verilen tarihin bir önceki haftanin yilin kaçıncı haftası olduğunu döner.
     */
    public static Date getBirOncekiHafta(Date argDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.WEEK_OF_YEAR, -1);
        return cal.getTime();
    }

    /**
     * Verilen tarihten verilen <code>fark</code> kadar önceki günü döner
     *
     * @param argDate date
     * @param fark    önceki gün sayısı
     * @return Date
     */
    public static Date getOncekiGun(Date argDate, int fark) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.DATE, -fark);
        return cal.getTime();
    }

    /**
     * Verilen tarih nesnesindeki <code>fark</code> kadar önceki saatini döner.
     *
     * @param argDate date
     * @param fark    önceki saat sayısı
     */
    public static Date getOncekiSaat(Date argDate, int fark) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(Calendar.HOUR, (fark * -1));
        return cal.getTime();
    }

    /**
     * Date.getHours methodu kullanımına alternatif olarak oluşturulmuştur. Verilen tarihe ait saati gün içi formatında integer türünde döner.
     */
    public static int getSaat(Date date1) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date1);
        return cal.get(Calendar.HOUR_OF_DAY);
    }

    public static Date calendarValueSonrasi(Date argDate, int argCalendarTip, int argValue) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(argDate);
        cal.add(argCalendarTip, argValue);
        return cal.getTime();
    }

    public static String calendarStr(Date date) {
        if (date != null) {
            Instant instant = date.toInstant();
            LocalDateTime ldt = instant.atOffset(zoneOffsetGetir()).toLocalDateTime();
            return ldt.format(DATETIME_FILE_NAME_FORMAT_CALENDAR);
        }
        return null;
    }

    public static Date minDateGetir() {
        return str2Date("01/01/1900");
    }

    public static Date maxDateGetir() {
        return str2Date("31/12/2099");
    }

    public static Date gunBasiGetir() {
        return saatOlustur(0, 0);
    }

    public static Date gunSonuGetir() {
        return saatOlustur(23, 59);
    }

    public static ZoneId zoneIdGetir() {
        return ZoneId.of("Europe/Istanbul");
    }

    public static ZoneOffset zoneOffsetGetir() {
        LocalDateTime now = LocalDateTime.now();
        ZoneId zoneId = zoneIdGetir();
        return zoneId.getRules().getOffset(now);
    }


    /**
     * iki tarih arasındaki iş gününü hesaplar
     */
    public static long isGunuHesapla(Date baslangicTarih, Date bitisTarih) {
        Calendar startCal = Calendar.getInstance();
        startCal.setTime(baslangicTarih);

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(bitisTarih);

        long workDays = 0;

        if (startCal.getTimeInMillis() == endCal.getTimeInMillis()) {
            return 0L;
        }

        if (startCal.getTimeInMillis() > endCal.getTimeInMillis()) {
            startCal.setTime(bitisTarih);
            endCal.setTime(baslangicTarih);
        }

        do {
            startCal.add(Calendar.DAY_OF_MONTH, 1);
            if (startCal.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY && startCal.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY) {
                ++workDays;
            }
        } while (startCal.getTimeInMillis() < endCal.getTimeInMillis());
        return workDays;
    }


    public static Date ekle(Date date, int field, int eklenecekMiktar) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        calendar.add(field, eklenecekMiktar);
        return calendar.getTime();
    }

    public static Date ayEkle(Date date, Integer aySayisi) {
        if (date == null) {
            throw new NullPointerException(MSG_TARIH_BOS);
        }

        LocalDateTime dateTime = date.toInstant().atOffset(zoneOffsetGetir()).toLocalDateTime();
        return Date.from(dateTime.plusMonths(aySayisi).toInstant(zoneOffsetGetir()));
    }


    /**
     * Verilen birinci tarih ikinci tarihden kucukse true doner.
     */
    public static boolean birinciTarihIkinciTarihtenKucukMu(Date date1, Date date2) {
        return date1.compareTo(date2) < 0;
    }

    /**
     * Verilen birinci tarih ikinci tarihden buyukse true doner.
     */
    public static boolean birinciTarihIkinciTarihtenBuyukMu(Date date1, Date date2) {
        return date1.compareTo(date2) > 0;
    }

    public static LocalDate convertToLocalDate(Date date) {
        if (date instanceof java.sql.Date)
            return ((java.sql.Date) date).toLocalDate();
        else // java.sql.Date extends java.util.Date olduğundan altaki hata veriyordu, üstteki eklendi.
            return date.toInstant().atZone(zoneIdGetir()).toLocalDate();
    }

    public static Date convertToDate(LocalDate date) {
        return Date.from(date.atStartOfDay(zoneIdGetir()).toInstant());
    }

    /**
     * İki tarih arasındaki farkı, zaman kısımlarını önemsemeden yıl ay gün şeklinde döndürür.
     * gun2Tarih metodundaki gibi 1 yıl 365 gün varsayılmaz.
     * 1 Ocak  2010 - 1 Ocak 2020 arası 10 yıl 0  ay 0 gündür.
     * 1 Şubat 2010 - 1 Ocak 2020 arası  9 yıl 11 ay 0 gündür.
     */
    public static String tarihFarkiYilAyGun(Date d1, Date d2) {
        Period period = tarihFarkiPeriod(d1, d2);
        return period.getYears() + " yıl, "
                + period.getMonths() + " ay, "
                + period.getDays() + " gün";
    }

    public static Period tarihFarkiPeriod(Date d1, Date d2) {
        LocalDate bas = DateUtils.convertToLocalDate(d1);
        LocalDate bit = DateUtils.convertToLocalDate(d2);
        return Period.between(bas, bit);
    }

    public static String ayYaziIleGetir(Date date) {
        StringBuilder sb = new StringBuilder();

        int gun = ayinKacinciGunu(date);
        int yil = hangiYil(date);
        String ayStr = sadeceAyYaziIle(date, false);

        sb.append(gun).append(" ").append(ayStr).append(" ").append(yil);
        return sb.toString();
    }

    public static String sadeceAyYaziIle(Date date, boolean upper) {
        String ayStr = "";
        int ay = hangiAy(date);
        switch (ay) {
            case 1:
                ayStr = "Ocak";
                break;
            case 2:
                ayStr = "Şubat";
                break;
            case 3:
                ayStr = "Mart";
                break;
            case 4:
                ayStr = "Nisan";
                break;
            case 5:
                ayStr = "Mayıs";
                break;
            case 6:
                ayStr = "Haziran";
                break;
            case 7:
                ayStr = "Temmuz";
                break;
            case 8:
                ayStr = "Ağustos";
                break;
            case 9:
                ayStr = "Eylül";
                break;
            case 10:
                ayStr = "Ekim";
                break;
            case 11:
                ayStr = "Kasım";
                break;
            case 12:
                ayStr = "Aralık";
                break;
            default:
                break;
        }
        if (upper) {
            return ayStr.toUpperCase(new Locale("tr", "TR"));
        } else {
            return ayStr;
        }
    }

    public static long timestampGetir() {
        return Instant.now().toEpochMilli();
    }

    public static Integer yasHesapla(Date dogrumTarih) {
        Calendar dogumCal = Calendar.getInstance();
        dogumCal.setTime(dogrumTarih);
        LocalDate dogumTarih = LocalDate.of(dogumCal.get(Calendar.YEAR), dogumCal.get(Calendar.MONTH) + 1, dogumCal.get(Calendar.DAY_OF_MONTH));
        Period diff = Period.between(dogumTarih, LocalDate.now());
        return diff.getYears();
    }

    public static LocalDateTime convertDateToLocalDateTime(Date date) {
        return date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    public static Date convertLocalDateTimeToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
}