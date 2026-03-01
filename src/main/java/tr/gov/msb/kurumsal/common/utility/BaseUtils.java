package tr.gov.msb.kurumsal.common.utility;

import com.fasterxml.jackson.annotation.JsonFilter;
import org.springframework.util.StringUtils;



import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BaseUtils {

    public static final Locale LOCALE_TR = new Locale("tr", "TR");
    public static final BigDecimal TOPLAM_SAYI_MAX = new BigDecimal(100);

    private BaseUtils() {
        //Bu sınıfın initlenmemesi için, default olarak public olan constructor private yapıldı.
    }

    /**
     * Verilen String değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(String x) {
        return (x == null || x.trim().equals(""));
    }

    public static boolean isEmpty(Object x) {
        return (x == null || x.equals(""));
    }

    /**
     * Verilen Boolean değeri null ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Boolean x) {
        return (x == null);
    }

    /**
     * Verilen Integer değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Integer x) {
        return (x == null || x == 0);
    }

    /**
     * Verilen Long değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Long x) {
        return (x == null || x == 0);
    }

    public static boolean isNotEmpty(Long x) {
        return !isEmpty(x);
    }

    /**
     * Verilen Number değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Number x) {
        return (x == null || x.intValue() == 0 || x.longValue() == 0 || x.doubleValue() == 0 || x.floatValue() == 0 ||
                x.shortValue() == 0 || x.byteValue() == 0);
    }

    /**
     * Verilen Collection değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Collection<?> x) {
        return (x == null || x.isEmpty());
    }

    public static boolean isNotEmpty(Collection<?> x) {
        return (x != null && !x.isEmpty());
    }

    /**
     * Verilen Collection değeri null  ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isNull(Collection<?> x) {
        return (x == null);
    }

    /**
     * Verilen Iterable değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Iterable<?> x) {
        return (x == null || !x.iterator().hasNext());
    }

    /**
     * Verilen Map değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Map<?, ?> x) {
        return (x == null || x.size() == 0);
    }

    /**
     * Verilen array null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Object[] x) {
        return (x == null || x.length == 0);
    }

    /**
     * Verilen BigDecimal değeri null veya boş ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(BigDecimal x) {
        return (x == null || x.compareTo(BigDecimal.ZERO) == 0);
    }

    /**
     * Verilen Date değeri null ise <code>true</code>, değilse <code>false</code> döndürür.
     */
    public static boolean isEmpty(Date x) {
        return (x == null);
    }

   boolean checkSize(Object[] x, int size) {
        return (x != null && x.length == size);
    }

    /**
     * Verilen Collection parametresi null veya verilen size'lardan birine eşit ise ise <code>true</code>, değilse
     * <code>false</code> döndürür.
     */
    public static boolean checkSize(Collection<?> x, Integer... size) {
        return (x != null && asSet(size).contains(x.size()));
    }

    /**
     * Verilen Map parametresi null veya verilen size'lardan birine eşit ise ise <code>true</code>, değilse
     * <code>false</code> döndürür.
     */
    public static boolean checkSize(Map<?, ?> x, Integer... size) {
        return (x != null && asSet(size).contains(x.size()));
    }

    /**
     * Verilen Array parametresi null veya verilen size'lardan birine eşit ise ise <code>true</code>, değilse
     * <code>false</code> döndürür.
     */
    public static boolean checkSize(Object[] x, Integer... size) {
        return (x != null && asSet(size).contains(x.length));
    }

    public static <T> Set<T> asSet(T... a) {
        Set<T> retVal = new HashSet<>(a.length);
        Collections.addAll(retVal, a);
        return retVal;
    }

    /**
     * Herhangi bir List<> içerisinde stream api ile distinct olarak filtreleme yapmak için
     * Ör: birimList.stream().filter(BaseUtils.distinctByKey(EntTmkBirimViewModel::getBirimNo)).collect(Collectors.toList());
     */
    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {

        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }
    /**
     * Herhangi bir List<> içerisinde stream api ile birden fazla alana göre distinct olarak filtreleme yapmak için
     * Ör: birimList.stream().filter(BaseUtils.distinctByKeys(EntTmkBirimViewModel::getBirimNo, EntTmkBirimViewModel::getKuvvetKod)).collect(Collectors.toList());
     */
    public static <T> Predicate<T> distinctByKeys(final Function<? super T, ?>... keyExtractors) {

        final Map<List<?>, Boolean> seen = new ConcurrentHashMap<>();
        return t -> {
            final List<?> keys = Arrays.stream(keyExtractors).map(ke -> ke.apply(t)).collect(Collectors.toList());

            return seen.putIfAbsent(keys, Boolean.TRUE) == null;
        };
    }


    /**
     * Verilen boolean parametresi null değil ve true ise <code>true</code> döner
     */
    public static boolean isTrue(Boolean b) {
        return b != null && b;
    }


    /**
     * Verilen boolean parametresi null değil ve false ise <code>false</code> döner
     */
    public static boolean isFalse(Boolean b) {
        return b != null && !b;
    }


    /**
     * Verilen string değeri boş değilse bütün boşlukları siler işlemi gerçekleştirir.
     */
    public static String trimAllWhiteSpaces(String stringValue) {
        return isEmpty(stringValue) ? null : StringUtils.trimAllWhitespace(stringValue);
    }

    /**
     * Verilen string değeri boş değilse stringin başındaki ve sonundaki boşlukları siler işlemi gerçekleştirir.
     */
    public static String trim(String stringValue) {
        return isEmpty(stringValue) ? null : StringUtils.trimWhitespace(stringValue);

    }

    /**
     * Verilen string değeri verilen maxLen değerine kadar alınır sonuna "..." eklenir.
     * <p><p>
     * <code>Örn: subString("1234567890", 5) -> "12..."</code>
     */
    public static String subString(String string, int maxLen) {
        if (string == null)
            return null;
        return string.length() <= maxLen ? string : (string.substring(0, maxLen - 3) + "...");
    }

    /**
     * Verilen string değeri verilen maxLen değerine kadar alınır.
     * <p>
     * subString("1234567890", 5) -> "12345"
     */
    public static String subString2(String s, int maxLen) {
        if (s == null)
            return null;
        return s.length() <= maxLen ? s : s.substring(0, maxLen);
    }

    /**
     * İçindeki I, ı ve İ karakterlerini i yaptıktan sonra toLowerCase metodunu çağırır.
     */
    public static String trLowerCase(String x) {
        return x == null ? null : x.replace('I', 'i').replace('İ', 'i')
                .replace('ı', 'i').toLowerCase();
    }


    /**
     * <b>Büyük</b> türkçe karakterlerini  <b>küçük</b> türkçe karakterlere çevirir.
     */
    public static String replaceTurkishChars(String s) {
        if (s == null)
            return null;
        return s.replace('Ç', 'ç').replace('Ğ', 'ğ').replace('İ', 'i').replace('I', 'ı')
                .replace('Ö', 'ö').replace('Ş', 'ş').replace('Ü', 'ü');
    }


    public static String generateString(int length) {
        if (length > 0) {
            int numBits = (int) (Math.floor(length * Math.log(36) / Math.log(2)));
            return new java.math.BigInteger(numBits, new SecureRandom()).toString(36);
        }
        return null;
    }

    public static boolean equals(Object a, Object b) {
        if (a == null && b == null)
            return true;
        if (a == null)
            return false;
        return a.equals(b);
    }

    @SuppressWarnings("unchecked")
    public static <T> int compareTo(Comparable<T> a, Comparable<T> b) {
        if (a == null && b == null)
            return 0;
        if (a == null)
            return -1;
        return a.compareTo((T) b);
    }

    public static String boslukKontrol(String sCumle, String sAraCumle) {
        StringBuilder builder = new StringBuilder(sCumle);
        if (!BaseUtils.isEmpty(sCumle))
            builder.append(sAraCumle).append(" ");
        return builder.toString();
    }

    public static boolean boslukVarMi(String s) {
        return StringUtils.containsWhitespace(s);
    }


    public static boolean toplamSayiKontrol(List<BigDecimal> list, BigDecimal max) {
        BigDecimal toplam = BigDecimal.ZERO;
        if (isEmpty(list)) {
            return true;
        }
        if (isEmpty(max)) {
            max = TOPLAM_SAYI_MAX;
        }
        for (BigDecimal sayi : list) {
            if (!isEmpty(sayi)) {
                toplam = toplam.add(sayi);
            }
            if (toplam.compareTo(max) > 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * .asd || asd. || . || .asd. --> null
     * asd.fgh --> fgh
     */
    public static String getFileExtensionName(String fileName) {
        if (BaseUtils.isEmpty(fileName))
            return null;
        int idx = fileName.lastIndexOf('.');
        if (idx < 0 || BaseUtils.compareTo(idx, fileName.length() - 1) == 0)
            return null;
        return fileName.substring(idx + 1);
    }

    public static boolean isObjectHasField(Object object, String fieldName) {
        return Arrays.stream(object.getClass().getDeclaredFields())
                .anyMatch(f -> f.getName().equals(fieldName));
    }

    public static Object getObjectFieldValue(Object object, String fieldName) {
        Field field;
        Object result = null;

        if (!isObjectHasField(object, fieldName))
            return null;

        try {
            field = object.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            result = field.get(object);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // Kasıtlı olarak boş bırakıldı.
        }

        return result;
    }


    public static Object[] createObjectArray(Object... o) {
        return o.clone();
    }

    public static String kelimelerinIlkHarfleriniGetir(String value) {
        if (isEmpty(value)) {
            return "";
        } else {
            value = trim(value);
            if (isEmpty(value)) {
                return "";
            } else {
                String[] kelimeler = value.split(" ");
                if (isEmpty(kelimeler)) {
                    return "";
                } else {
                    return Arrays.stream(kelimeler).map(e -> e.substring(0, 1).toUpperCase()).collect(Collectors.joining());
                }
            }
        }
    }

    public static String kelimelerinIlkHarfleriniBuyukYap(String value) {
        if (!StringUtils.isEmpty(value)) {
            return "";
        }
        String[] kelimeler = value.split("\\s");
        StringBuilder sonuc = new StringBuilder();

        for (String kelime : kelimeler) {
            sonuc.append(Character.toTitleCase(kelime.charAt(0)))
                    .append(kelime.toLowerCase().substring(1))
                    .append(" ");
        }

        return sonuc.toString().trim();
    }



    public enum Obj2StrEnum {
        /**
         * Tarihi dakika hassasiyetinde göster
         */
        DATE_MINUTE,
        /**
         * Tarihi saniye hassasiyetinde göster
         */
        DATE_SECOND,
        /**
         * Tarihin saat ve dakikasını göster
         */
        HOUR_MIN,
        /**
         * Tarihin saat, dakika ve saniyesini göster
         */
        HOUR_MIN_SEC,

        /**
         * Bigdecimal için #,###.# formatı
         */
        SCALE_4_1,
        /**
         * Bigdecimal için #,###.## formatı
         */
        SCALE_4_2,
        /**
         * Bigdecimal için ##.#### formatı
         */
        SCALE_2_4,

        SCALE_4_3_TR
    }


    public static String formatNumber(BigDecimal decimal, int maxFractionDigit, int minFractionDigit) {

        if (isEmpty(decimal)) {
            return "";
        } else {
            DecimalFormat df = new DecimalFormat();
            df.setMaximumFractionDigits(maxFractionDigit);
            df.setMinimumFractionDigits(minFractionDigit);
            df.setDecimalSeparatorAlwaysShown(true);
            return df.format(decimal);
        }
    }

    public static String formatNumber(Long number) {
        if (isEmpty(number)) {
            return "";
        } else {
            DecimalFormat df = new DecimalFormat();
            df.getDecimalFormatSymbols().setGroupingSeparator('.');
            return df.format(number);
        }
    }
    public static class AlphabeticSequence {

        private AlphabeticSequence() {
            //initlenmemesi için yazılmıştır
        }

        private static final String ALPHABET = "ABCÇDEFGĞHIİJKLMNOÖPRSŞTUÜVYZ";
        private static final char FIRST = ALPHABET.charAt(0);
        private static final char LAST = ALPHABET.charAt(ALPHABET.length() - 1);

        public static String getNext(String str) {
            if (isEmpty(str))
                return String.valueOf(FIRST);

            StringBuilder sb = new StringBuilder(str.toUpperCase());
            for (int i = str.length() - 1; i >= 0; i--) {
                if (sb.charAt(i) != LAST) {
                    sb.setCharAt(i, ALPHABET.charAt(ALPHABET.indexOf(sb.charAt(i)) + 1));
                    return sb.toString();
                }
                sb.setCharAt(i, FIRST);
            }
            sb.append(FIRST);
            return sb.toString();
        }
    }

    @JsonFilter("FilterOnlyIdAndUuid")
    private class HvlModelMixIn {
    }
}
