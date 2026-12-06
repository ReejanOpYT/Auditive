package org.schabi.newpipe.extractor.utils;

import defpackage.f20;
import defpackage.f34;
import defpackage.g20;
import defpackage.g21;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class Parser {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class RegexException extends ParsingException {
        public RegexException(String str) {
            super(str);
        }
    }

    private Parser() {
    }

    public static Map<String, String> compatParseMap(String str) {
        return (Map) Arrays.stream(str.split("&")).map(new f34((byte) 12)).filter(new f20((byte) 6)).collect(Collectors.toMap(new f34((byte) 13), new f34((byte) 14), new g20((byte) 1)));
    }

    public static boolean isMatch(String str, String str2) {
        return isMatch(Pattern.compile(str), str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String[] lambda$compatParseMap$0(String str) {
        return str.split("=");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$compatParseMap$1(String[] strArr) {
        return strArr.length > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$compatParseMap$2(String[] strArr) {
        return strArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$compatParseMap$3(String[] strArr) {
        return Utils.decodeUrlUtf8(strArr[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$compatParseMap$4(String str, String str2) {
        return str2;
    }

    public static String matchGroup(String str, String str2, int i) {
        return matchGroup(Pattern.compile(str), str2, i);
    }

    public static String matchGroup1(String str, String str2) {
        return matchGroup(str, str2, 1);
    }

    public static String matchGroup1MultiplePatterns(Pattern[] patternArr, String str) {
        return matchMultiplePatterns(patternArr, str).group(1);
    }

    public static Matcher matchMultiplePatterns(Pattern[] patternArr, String str) throws RegexException {
        RegexException regexException = null;
        for (Pattern pattern : patternArr) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher;
            }
            if (regexException == null) {
                regexException = new RegexException(g21.p("Failed to find pattern \"", pattern.pattern(), "\"", str.length() <= 1000 ? g21.o("inside of \"", str, "\"") : VideoStream.RESOLUTION_UNKNOWN));
            }
        }
        if (regexException != null) {
            throw regexException;
        }
        throw new RegexException("Empty patterns array passed to matchMultiplePatterns");
    }

    public static Matcher matchOrThrow(Pattern pattern, String str) throws RegexException {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher;
        }
        String strO = g21.o("Failed to find pattern \"", pattern.pattern(), "\"");
        if (str.length() <= 1024) {
            strO = g21.p(strO, " inside of \"", str, "\"");
        }
        throw new RegexException(strO);
    }

    public static String matchGroup1(Pattern pattern, String str) {
        return matchGroup(pattern, str, 1);
    }

    public static boolean isMatch(Pattern pattern, String str) {
        return pattern.matcher(str).find();
    }

    public static String matchGroup(Pattern pattern, String str, int i) {
        return matchOrThrow(pattern, str).group(i);
    }
}
