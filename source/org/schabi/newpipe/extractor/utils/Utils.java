package org.schabi.newpipe.extractor.utils;

import defpackage.ed0;
import defpackage.f20;
import defpackage.f34;
import defpackage.gn4;
import defpackage.hs6;
import defpackage.i20;
import defpackage.ol7;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class Utils {
    public static final String HTTP = "http://";
    public static final String HTTPS = "https://";
    private static final Pattern M_PATTERN = Pattern.compile("(https?)?://m\\.");
    private static final Pattern WWW_PATTERN = Pattern.compile("(https?)?://www\\.");

    private Utils() {
    }

    public static void checkUrl(Pattern pattern, String str) throws ParsingException {
        if (isNullOrEmpty(str)) {
            ed0.j("Url can't be null or empty");
        } else {
            if (Parser.isMatch(pattern, str.toLowerCase())) {
                return;
            }
            hs6.n("Url doesn't match the pattern");
        }
    }

    public static String decodeUrlUtf8(String str) {
        return URLDecoder.decode(str, StandardCharsets.UTF_8);
    }

    public static String encodeUrlUtf8(String str) {
        return URLEncoder.encode(str, StandardCharsets.UTF_8);
    }

    public static String followGoogleRedirectIfNeeded(String str) {
        try {
            URL urlStringToURL = stringToURL(str);
            return (urlStringToURL.getHost().contains("google") && urlStringToURL.getPath().equals("/url")) ? decodeUrlUtf8(Parser.matchGroup1("&url=([^&]+)(?:&|$)", str)) : str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static String getBaseUrl(String str) throws ParsingException {
        try {
            URL urlStringToURL = stringToURL(str);
            return urlStringToURL.getProtocol() + "://" + urlStringToURL.getAuthority();
        } catch (MalformedURLException e) {
            String message = e.getMessage();
            if (message.startsWith("unknown protocol: ")) {
                return message.substring(18);
            }
            throw new ParsingException(gn4.p("Malformed url: ", str), e);
        }
    }

    public static String getQueryValue(URL url, String str) {
        String query = url.getQuery();
        if (query == null) {
            return null;
        }
        for (String str2 : query.split("&")) {
            String[] strArrSplit = str2.split("=", 2);
            if (decodeUrlUtf8(strArrSplit[0]).equals(str)) {
                return decodeUrlUtf8(strArrSplit[1]);
            }
        }
        return null;
    }

    public static String getStringResultFromRegexArray(String str, String[] strArr, int i) {
        return getStringResultFromRegexArray(str, (Pattern[]) Arrays.stream(strArr).filter(new f20((byte) 8)).map(new f34((byte) 21)).toArray(new ol7()), i);
    }

    public static boolean isBlank(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }

    public static boolean isHTTP(URL url) {
        String protocol = url.getProtocol();
        if (protocol.equals("http") || protocol.equals("https")) {
            return url.getPort() == -1 || (url.getPort() == url.getDefaultPort());
        }
        return false;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static String join(String str, String str2, Map<? extends CharSequence, ? extends CharSequence> map) {
        return (String) map.entrySet().stream().map(new i20(str2, (byte) 4)).collect(Collectors.joining(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pattern[] lambda$getStringResultFromRegexArray$2(int i) {
        return new Pattern[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$join$0(String str, Map.Entry entry) {
        return entry.getKey() + str + entry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$nonEmptyAndNullJoin$1(String str) {
        return (isNullOrEmpty(str) || str.equals("null")) ? false : true;
    }

    public static long mixedNumberWordToLong(String str) {
        String strMatchGroup;
        double d;
        try {
            strMatchGroup = Parser.matchGroup("[\\d]+([\\.,][\\d]+)?([KMBkmb])+", str, 2);
        } catch (ParsingException unused) {
            strMatchGroup = VideoStream.RESOLUTION_UNKNOWN;
        }
        double d2 = Double.parseDouble(Parser.matchGroup1("([\\d]+([\\.,][\\d]+)?)", str).replace(",", "."));
        String upperCase = strMatchGroup.toUpperCase();
        upperCase.getClass();
        switch (upperCase) {
            case "B":
                d = 1.0E9d;
                break;
            case "K":
                d = 1000.0d;
                break;
            case "M":
                d = 1000000.0d;
                break;
            default:
                return (long) d2;
        }
        return (long) (d2 * d);
    }

    public static String nonEmptyAndNullJoin(CharSequence charSequence, String... strArr) {
        return (String) Arrays.stream(strArr).filter(new f20((byte) 9)).collect(Collectors.joining(charSequence));
    }

    public static String removeMAndWWWFromUrl(String str) {
        if (M_PATTERN.matcher(str).find()) {
            return str.replace("m.", VideoStream.RESOLUTION_UNKNOWN);
        }
        return WWW_PATTERN.matcher(str).find() ? str.replace("www.", VideoStream.RESOLUTION_UNKNOWN) : str;
    }

    public static String removeNonDigitCharacters(String str) {
        return str.replaceAll("\\D+", VideoStream.RESOLUTION_UNKNOWN);
    }

    public static String removeUTF8BOM(String str) {
        if (str.startsWith("\ufeff")) {
            str = str.substring(1);
        }
        return str.endsWith("\ufeff") ? str.substring(0, str.length() - 1) : str;
    }

    public static String replaceHttpWithHttps(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith(HTTP) ? HTTPS.concat(str.substring(7)) : str;
    }

    public static URL stringToURL(String str) throws MalformedURLException {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            if (e.getMessage().equals("no protocol: " + str)) {
                return new URL(gn4.p(HTTPS, str));
            }
            throw e;
        }
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <K, V> boolean isNullOrEmpty(Map<K, V> map) {
        return map == null || map.isEmpty();
    }

    public static void checkUrl(String str, String str2) throws ParsingException {
        checkUrl(Pattern.compile(str), str2);
    }

    public static String getStringResultFromRegexArray(String str, Pattern[] patternArr) {
        return getStringResultFromRegexArray(str, patternArr, 0);
    }

    public static String getStringResultFromRegexArray(String str, String[] strArr) {
        return getStringResultFromRegexArray(str, strArr, 0);
    }

    public static String getStringResultFromRegexArray(String str, Pattern[] patternArr, int i) throws Parser.RegexException {
        for (Pattern pattern : patternArr) {
            try {
                String strMatchGroup = Parser.matchGroup(pattern, str, i);
                if (strMatchGroup != null) {
                    return strMatchGroup;
                }
            } catch (Parser.RegexException unused) {
            }
        }
        throw new Parser.RegexException(gn4.l(i, "No regex matched the input on group "));
    }
}
